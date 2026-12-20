package com.crabgrassbr.telacopy.designsystem

import org.junit.Assert.*
import org.junit.Test

class MotionTest {
    @Test fun reducedOverridesImmersive() {
        assertEquals(Effects(0, 0f, 4), motion(false, true, true))
        assertEquals(0, motion(true, false, false).duration)
        assertTrue(motion(false, true, false).glow > motion(false, false, false).glow)
    }
}
