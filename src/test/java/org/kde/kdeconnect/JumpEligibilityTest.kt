package org.kde.kdeconnect

import org.junit.Assert.assertEquals
import org.junit.Test

class JumpEligibilityTest {
    @Test fun onlyPairedLiveComputersWithSharing() {
        for (type in DeviceType.entries) for (mask in 0..31) {
            fun enabled(bit: Int) = (mask and bit) != 0
            val expected = mask == 31 && type in setOf(DeviceType.DESKTOP, DeviceType.LAPTOP)
            assertEquals(expected, eligibleComputer(type, enabled(1), enabled(2), enabled(4), enabled(8), enabled(16)))
        }
    }
}
