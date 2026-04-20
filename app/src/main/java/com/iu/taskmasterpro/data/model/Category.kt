package com.iu.taskmasterpro.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

/**
 * Entity representing a category for organizing tasks.
 * 
 * Categories help users organize their tasks into logical groups
 * such as Work, Study, Personal, etc. Each category can have
 * its own color and icon for visual distinction.
 * 
 * @property id Unique identifier for the category
 * @property name Display name of the category
 * @property color Color code for the category (hex string)
 * @property icon Icon name or resource identifier
 * @property createdAt Timestamp when the category was created
 * @property isDefault Whether this is a default system category
 * @property sortOrder Order in which categories should be displayed
 */
@Entity(
    tableName = "categories",
    indices = [
        Index(value = ["name"], unique = true),
        Index(value = ["sortOrder"])
    ]
)
@Parcelize
data class Category(
    @PrimaryKey
    val id: String,
    
    val name: String,
    
    val color: String = "#2196F3", // Default blue color
    
    val icon: String = "label", // Default icon
    
    val createdAt: Long = System.currentTimeMillis(),
    
    val isDefault: Boolean = false,
    
    val sortOrder: Int = 0
) : Parcelable {
    
    /**
     * Gets the Android color resource ID for this category's color.
     * Returns the hex color if no matching resource is found.
     */
    fun getColorResourceId(): Int {
        return when (color.lowercase()) {
            "#2196f3" -> android.R.color.holo_blue_dark
            "#f44336" -> android.R.color.holo_red_dark
            "#4caf50" -> android.R.color.holo_green_dark
            "#ff9800" -> android.R.color.holo_orange_dark
            "#9c27b0" -> android.R.color.holo_purple
            "#009688" -> android.R.color.holo_blue_dark
            "#795548" -> android.R.color.holo_orange_dark
            "#607d8b" -> android.R.color.darker_gray
            else -> android.R.color.holo_blue_dark
        }
    }
    
    /**
     * Checks if this is a system default category that cannot be deleted.
     */
    fun isSystemCategory(): Boolean {
        return isDefault || DEFAULT_CATEGORIES.any { it.name.equals(name, ignoreCase = true) }
    }
    
    companion object {
        /**
         * Default system categories that should be available to all users.
         */
        val DEFAULT_CATEGORIES = listOf(
            Category(
                id = "cat_work",
                name = "Arbeit",
                color = "#2196F3",
                icon = "work",
                isDefault = true,
                sortOrder = 1
            ),
            Category(
                id = "cat_study",
                name = "Studium",
                color = "#9C27B0",
                icon = "school",
                isDefault = true,
                sortOrder = 2
            ),
            Category(
                id = "cat_personal",
                name = "Privat",
                color = "#4CAF50",
                icon = "person",
                isDefault = true,
                sortOrder = 3
            ),
            Category(
                id = "cat_health",
                name = "Gesundheit",
                color = "#F44336",
                icon = "favorite",
                isDefault = true,
                sortOrder = 4
            ),
            Category(
                id = "cat_shopping",
                name = "Einkaufen",
                color = "#FF9800",
                icon = "shopping_cart",
                isDefault = true,
                sortOrder = 5
            )
        )
    }
}
