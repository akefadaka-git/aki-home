package com.aki.home

import org.junit.Assert.assertEquals
import org.junit.Test

class AppIdentityTest {
    @Test
    fun productNameIsStable() {
        assertEquals("Aki Home", AppIdentity.NAME)
    }
}
