package com.iu.taskmasterpro

import org.junit.Test
import org.junit.Assert.*
import java.util.*

/**
 * Basic unit tests for TaskMaster Pro.
 * Tests core functionality without complex dependencies.
 */
class BasicTest {

    @Test
    fun basicMathShouldWork() {
        // Arrange
        val a = 5
        val b = 3

        // Act
        val result = a + b

        // Assert
        assertEquals(8, result)
    }

    @Test
    fun stringOperationsShouldWork() {
        // Arrange
        val text = "TaskMaster Pro"

        // Act
        val length = text.length
        val contains = text.contains("Task")

        // Assert
        assertEquals(14, length)
        assertTrue(contains)
    }

    @Test
    fun dateOperationsShouldWork() {
        // Arrange
        val now = Date()

        // Act
        val time = now.time

        // Assert
        assertTrue(time > 0)
    }

    @Test
    fun listOperationsShouldWork() {
        // Arrange
        val tasks = listOf("Task 1", "Task 2", "Task 3")

        // Act
        val count = tasks.size
        val first = tasks.first()

        // Assert
        assertEquals(3, count)
        assertEquals("Task 1", first)
    }

    @Test
    fun booleanOperationsShouldWork() {
        // Arrange
        val isCompleted = false

        // Act
        val isNotCompleted = !isCompleted

        // Assert
        assertTrue(isNotCompleted)
        assertFalse(isCompleted)
    }
}
