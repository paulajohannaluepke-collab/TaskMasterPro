package com.iu.taskmasterpro

import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*

/**
 * Simple Android instrumentation tests.
 * No Hilt, no ActivityScenarioRule - just basic tests.
 */
@RunWith(AndroidJUnit4::class)
class SimpleAndroidTest {

    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.iu.taskmasterpro.debug", appContext.packageName)
    }

    @Test
    fun basicMathTest() {
        // Arrange
        val a = 5
        val b = 3

        // Act
        val result = a + b

        // Assert
        assertEquals(8, result)
    }

    @Test
    fun stringTest() {
        // Arrange
        val text = "TaskMaster Pro"

        // Act
        val length = text.length

        // Assert
        assertEquals(14, length)
    }

    @Test
    fun booleanTest() {
        // Arrange
        val isTrue = true

        // Act
        val isFalse = !isTrue

        // Assert
        assertFalse(isFalse)
        assertTrue(isTrue)
    }
}
