# Deployment Guide für TaskMaster Pro

## **GitHub Repository Setup**

### **1. Repository erstellen**
```bash
# Auf GitHub:
# 1. Neues Repository erstellen: "TaskMasterPro"
# 2. Description: "Modern Android Task Management App"
# 3. Public Repository
# 4. Initialize with README (überspringen - haben wir schon)
# 5. Add .gitignore (überspringen - haben wir schon)
# 6. Choose license (überspringen - haben wir schon)

# Remote hinzufügen:
git remote add origin https://github.com/yourusername/TaskMasterPro.git
git branch -M main
git push -u origin main
```

### **2. Repository konfigurieren**
```bash
# GitHub Pages für Documentation aktivieren
# Settings > Pages > Source: Deploy from branch > main > /docs

# GitHub Actions für CI/CD
# .github/workflows/ci.yml erstellen
```

## **Build & Release**

### **1. Release Build**
```bash
# Clean Build
./gradlew clean

# Release APK erstellen
./gradlew assembleRelease

# Debug APK erstellen
./gradlew assembleDebug

# Test durchführen
./gradlew test
./gradlew connectedAndroidTest
```

### **2. APK Signierung**
```bash
# Keystore erstellen (einmalig)
keytool -genkey -v -keystore taskmaster-release.keystore -alias taskmaster -keyalg RSA -keysize 2048 -validity 10000

# Gradle konfigurieren
# In app/build.gradle signingConfigs hinzufügen
```

### **3. Release auf GitHub**
```bash
# Tag erstellen
git tag -a v1.0.0 -m "Release version 1.0.0"
git push origin v1.0.0

# Release auf GitHub erstellen
# Repository > Releases > Create new release
# Tag: v1.0.0
# Title: TaskMaster Pro v1.0.0
# Description: Release Notes
# Assets: app/build/outputs/apk/release/app-release.apk
```

## **Google Play Store**

### **1. Developer Account**
```bash
# 1. Google Play Developer Account erstellen ($25 einmalig)
# 2. App-Daten ausfüllen
# 3. Store Listing vorbereiten
```

### **2. App Upload**
```bash
# 1. Play Console > App erstellen
# 2. Store Entry ausfüllen
# 3. App Content (Inhalt bewerten)
# 4. App Release
#   - Internal Testing (zuerst)
#   - Closed Testing
#   - Open Testing
#   - Production Release
```

### **3. Store Assets**
```
# Benötigte Assets:
- App Icon (512x512px)
- Feature Graphic (1024x500px)
- Screenshots (Phone: 320-3840px, Tablet: 600-7680px)
- Promo Video (optional)
```

## **Continuous Integration**

### **GitHub Actions Workflow**
```yaml
# .github/workflows/ci.yml
name: CI/CD Pipeline

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    - name: Cache Gradle packages
      uses: actions/cache@v3
      with:
        path: |
          ~/.gradle/caches
          ~/.gradle/wrapper
        key: ${{ runner.os }}-gradle-${{ hashFiles('**/*.gradle*', '**/gradle-wrapper.properties') }}
        restore-keys: |
          ${{ runner.os }}-gradle-
    - name: Grant execute permission for gradlew
      run: chmod +x gradlew
    - name: Run tests
      run: ./gradlew test
    - name: Run lint
      run: ./gradlew lint
    - name: Build debug APK
      run: ./gradlew assembleDebug
    - name: Upload APK
      uses: actions/upload-artifact@v3
      with:
        name: debug-apk
        path: app/build/outputs/apk/debug/app-debug.apk
```

## **Monitoring & Analytics**

### **Firebase Integration**
```bash
# 1. Firebase Projekt erstellen
# 2. Android App hinzufügen
# 3. google-services.json herunterladen
# 4. In app/src/main/google-services.json platzieren
# 5. Dependencies hinzufügen
```

### **Crashlytics**
```kotlin
// In MainActivity.kt
import com.google.firebase.crashlytics.FirebaseCrashlytics

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Crashlytics initialisieren
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true)
    }
}
```

### **Performance Monitoring**
```kotlin
// Performance Traces
val trace = FirebasePerformance.getInstance().newTrace("task_creation_trace")
trace.start()
// ... Task Creation Logic ...
trace.stop()
```

## **Version Management**

### **Semantic Versioning**
```
MAJOR.MINOR.PATCH
- MAJOR: Breaking Changes
- MINOR: New Features
- PATCH: Bug Fixes

Beispiele:
- v1.0.0 - Initial Release
- v1.1.0 - Cloud Sync Feature
- v1.1.1 - Bug Fix für Calendar
- v2.0.0 - Major Architecture Change
```

### **Release Process**
```bash
# 1. Feature Branch
git checkout -b feature/cloud-sync
# ... develop feature ...
git commit -m "feat: Add cloud synchronization"

# 2. Merge to main
git checkout main
git merge feature/cloud-sync

# 3. Version bump
# In build.gradle:
versionCode 2
versionName "1.1.0"

# 4. Tag & Release
git tag -a v1.1.0 -m "Add cloud synchronization"
git push origin v1.1.0
```

## **Backup & Recovery**

### **Source Code Backup**
```bash
# GitHub als primärer Backup
# Zusätzlicher Backup:
git remote add backup https://gitlab.com/yourusername/TaskMasterPro.git
git push backup main
```

### **Database Backup**
```kotlin
// Database Export
fun exportDatabase(context: Context) {
    val dbFile = context.getDatabasePath("taskmaster_database")
    val backupFile = File(context.getExternalFilesDir(null), "taskmaster_backup.db")
    
    dbFile.copyTo(backupFile, overwrite = true)
}
```

## **Security**

### **API Keys**
```bash
# Keine API Keys im Code!
# Verwende local.properties:
API_KEY="your_api_key_here"

# In build.gradle:
android {
    defaultConfig {
        buildConfigField "String", "API_KEY", "\"${getProperty('API_KEY')}\""
    }
}
```

### **ProGuard**
```kotlin
// In build.gradle:
buildTypes {
    release {
        minifyEnabled true
        proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
    }
}
```

## **Troubleshooting**

### **Common Issues**
```bash
# Gradle Sync Problems
./gradlew clean
./gradlew build --refresh-dependencies

# Build Errors
./gradlew assembleDebug --stacktrace

# Test Failures
./gradlew test --info

# Lint Issues
./gradlew lintDebug
```

### **Performance Issues**
```bash
# Memory Leaks
./gradlew assembleDebug
# Android Studio > Profiler > Memory

# Slow Startup
./gradlew assembleDebug
# Android Studio > Profiler > CPU
```

## **Next Steps**

### **Immediate Actions**
1. **GitHub Repository erstellen**
2. **Remote hinzufügen und pushen**
3. **GitHub Actions einrichten**
4. **Release v1.0.0 erstellen**

### **Future Enhancements**
1. **CI/CD Pipeline erweitern**
2. **Firebase Analytics integrieren**
3. **Google Play Store vorbereiten**
4. **Beta Testing starten**

---

**Deployment Ready!** 

TaskMaster Pro ist jetzt vollständig für Git und Deployment vorbereitet.
