package org.kde.kdeconnect

import android.content.ContentProvider
import android.content.ContentValues
import android.content.pm.PackageManager
import android.database.Cursor
import android.net.Uri
import android.os.Binder
import android.os.Bundle
import android.os.UserHandle
import org.kde.kdeconnect.plugins.share.SharePlugin

/** Same-profile ROM Jump only. Discovery never receives the selected text. */
class JumpProvider : ContentProvider() {
    override fun onCreate() = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle {
        val uid = Binder.getCallingUid()
        val pm = requireNotNull(context).packageManager
        if (callingPackage != "app.plait.jump" || UserHandle.getUserHandleForUid(uid) != android.os.Process.myUserHandle() ||
            pm.checkSignatures(uid, android.os.Process.myUid()) != PackageManager.SIGNATURE_MATCH
        ) throw SecurityException()

        val devices = KdeConnect.getInstance().devices
        return Bundle().apply {
            when (method) {
                "list" -> devices.values.filter { it.canReceive() }.forEach { putString(it.deviceId, it.name) }
                "send" -> {
                    val text = extras?.getString("text") ?: return@apply
                    if (text.isBlank() || text.length > 16000 || extras.getBoolean("sensitive", true)) return@apply
                    val packet = NetworkPacket(SHARE)
                    packet["text"] = text
                    val target = devices[arg ?: return@apply] ?: return@apply
                    if (target.canReceive()) putBoolean("sent", target.sendPacketBlocking(packet))
                }
            }
        }
    }

    private fun Device.canReceive() = eligibleComputer(deviceType, isPaired, isReachable,
        hasComputerLinks(SHARE), deviceInfo.incomingCapabilities?.contains(SHARE) == true,
        getPlugin<SharePlugin>() != null)

    override fun query(uri: Uri, projection: Array<out String>?, selection: String?, selectionArgs: Array<out String>?, sortOrder: String?): Cursor? = null
    override fun getType(uri: Uri): String? = null
    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?) = 0
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?) = 0

    private companion object { const val SHARE = "kdeconnect.share.request" }
}

internal fun eligibleComputer(type: DeviceType, paired: Boolean, reachable: Boolean,
                             liveSupport: Boolean, acceptsShare: Boolean, plugin: Boolean) =
    (type == DeviceType.DESKTOP || type == DeviceType.LAPTOP) &&
        paired && reachable && liveSupport && acceptsShare && plugin
