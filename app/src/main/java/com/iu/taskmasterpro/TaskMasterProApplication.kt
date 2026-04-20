package com.iu.taskmasterpro

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Main application class for TaskMaster Pro.
 * 
 * This class is responsible for initializing the application and setting up
 * dependency injection with Hilt. It extends Application and is annotated
 * with @HiltAndroidApp to trigger Hilt's code generation.
 * 
 * @author IU Student
 * @version 1.0.0
 */
@HiltAndroidApp
class TaskMasterProApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize any application-wide components here
        // For example: logging, analytics, crash reporting, etc.
        
        // Note: Database initialization is handled by Hilt modules
        // and Room's callback mechanism
    }
}
