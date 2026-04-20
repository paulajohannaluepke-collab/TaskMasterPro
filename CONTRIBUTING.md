# Contributing to TaskMaster Pro

Vielen Dank für dein Interesse an TaskMaster Pro! Diese Anleitung hilft dir dabei, zum Projekt beizutragen.

## **Wie man beiträgt**

### **1. Issues melden**

**Bug Reports:**
- Verwende das [GitHub Issue Template](https://github.com/yourusername/TaskMasterPro/issues/new?assignees=&labels=bug&template=bug_report.md)
- Beschreibe das Problem detailliert
- Füge Screenshots und Log-Ausgaben hinzu

**Feature Requests:**
- Verwende das [Feature Request Template](https://github.com/yourusername/TaskMasterPro/issues/new?assignees=&labels=enhancement&template=feature_request.md)
- Beschreibe den Use Case
- Erkläre warum das Feature nützlich ist

### **2. Code beitragen**

**Voraussetzungen:**
- Android Studio Hedgehog | 2023.1.1+
- Kotlin 1.9.0+
- Git Kenntnisse

**Schritte:**

1. **Fork Repository**
   ```bash
   # Fork auf GitHub erstellen
   git clone https://github.com/yourusername/TaskMasterPro.git
   ```

2. **Feature Branch erstellen**
   ```bash
   git checkout -b feature/amazing-feature
   ```

3. **Code schreiben**
   - Folge den [Code Style Guidelines](#code-style)
   - Schreibe Tests
   - Dokumentiere Änderungen

4. **Commits erstellen**
   ```bash
   git add .
   git commit -m "feat: Add amazing feature"
   ```

5. **Push & Pull Request**
   ```bash
   git push origin feature/amazing-feature
   # Pull Request auf GitHub erstellen
   ```

## **Code Style**

### **Kotlin Guidelines**
- Folge [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Verwende camelCase für Variablen
- Verwende PascalCase für Klassen
- Schreibe KDoc Kommentare

### **Beispiel:**
```kotlin
/**
 * Represents a task with priority and category.
 * 
 * @property id Unique identifier
 * @property title Task title
 * @property priority Task priority level
 * @property category Task category
 */
data class TaskItem(
    val id: String,
    val title: String,
    val priority: TaskPriority,
    val category: TaskCategory
) {
    /**
     * Checks if the task is high priority.
     * 
     * @return true if priority is high
     */
    fun isHighPriority(): Boolean = priority == TaskPriority.high
}
```

### **Compose UI Guidelines**
- Verwende `@Composable` Functions
- Halte Components klein und wiederverwendbar
- Verwende `remember` für State
- Verwende `Modifier` für Styling

### **Beispiel:**
```kotlin
@Composable
fun TaskCard(
    task: TaskItem,
    onTaskClick: (TaskItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        // Card content
    }
}
```

## **Testing**

### **Unit Tests**
- Schreibe Tests für Business Logic
- Verwende JUnit 5
- Mock Dependencies mit Mockito

### **Beispiel:**
```kotlin
@Test
fun `when task is high priority, should return true`() {
    // Given
    val task = TaskItem(
        id = "1",
        title = "Important Task",
        priority = TaskPriority.high,
        category = TaskCategory.work
    )
    
    // When
    val result = task.isHighPriority()
    
    // Then
    assertTrue(result)
}
```

### **UI Tests**
- Schreibe Tests für UI Components
- Verwende Compose Testing
- Teste User Interactions

### **Beispiel:**
```kotlin
@Test
fun `when task card is clicked, should trigger callback`() {
    var clickedTask: TaskItem? = null
    
    composeTestRule.setContent {
        TaskCard(
            task = sampleTask,
            onTaskClick = { clickedTask = it }
        )
    }
    
    composeTestRule
        .onNodeWithText(sampleTask.title)
        .performClick()
    
    assertEquals(sampleTask, clickedTask)
}
```

## **Pull Request Guidelines**

### **PR Checklist:**
- [ ] Code folgt Style Guidelines
- [ ] Tests sind geschrieben und bestanden
- [ ] Documentation ist aktualisiert
- [ ] Commits folgen [Conventional Commits](https://www.conventionalcommits.org/)
- [ ] PR hat beschreibenden Titel
- [ ] PR hat detaillierte Beschreibung

### **PR Template:**
```markdown
## Description
Beschreibung der Änderungen...

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Breaking change
- [ ] Documentation update

## Testing
- [ ] Unit tests written
- [ ] UI tests written
- [ ] Manual testing completed

## Screenshots
Füge Screenshots hinzu wenn applicable...

## Checklist
- [ ] My code follows the style guidelines
- [ ] I have performed a self-review
- [ ] I have commented my code
- [ ] I have added documentation
```

## **Development Workflow**

### **Environment Setup**
1. **Android Studio installieren**
2. **Git konfigurieren**
3. **Repository klonen**
4. **Gradle sync**
5. **Build ausführen**

### **Branch Strategy**
- **main** - Production Code
- **develop** - Integration Branch
- **feature/*** - New Features
- **bugfix/*** - Bug Fixes
- **hotfix/*** - Critical Fixes

### **Commit Messages**
Folge Conventional Commits:
- `feat:` - New Features
- `fix:` - Bug Fixes
- `docs:` - Documentation
- `style:` - Code Style
- `refactor:` - Refactoring
- `test:` - Tests
- `chore:` - Maintenance

### **Beispiele:**
```bash
git commit -m "feat: Add task priority filtering"
git commit -m "fix: Resolve calendar navigation crash"
git commit -m "docs: Update API documentation"
```

## **Code Review**

### **Review Process**
1. **Automated Checks** - CI/CD Pipeline
2. **Peer Review** - Mindestens 1 Reviewer
3. **Approval** - Maintainer Approval
4. **Merge** - Squash & Merge

### **Review Guidelines**
- **Code Quality** - Clean Code Principles
- **Performance** - No Regressions
- **Security** - No Vulnerabilities
- **Documentation** - Complete & Accurate
- **Testing** - Adequate Coverage

## **Community**

### **Discord Server**
- **#general** - General Discussion
- **#help** - Development Help
- **#showcase** - Feature Demos
- **#ideas** - Feature Requests

### **GitHub Discussions**
- **Announcements** - Project Updates
- **Q&A** - Development Questions
- **Show and Tell** - Feature Demos

## **Recognition**

### **Contributors**
Alle Contributors werden im README und auf der Projektseite erwähnt.

### **Hall of Fame**
- **Top Contributors** - Most PRs merged
- **Bug Hunters** - Most bugs reported
- **Feature Champions** - Most impactful features

## **Support**

### **Getting Help**
- **GitHub Issues** - Bug Reports & Feature Requests
- **Discord** - Real-time Help
- **Email** - Direct Contact

### **Resources**
- **Documentation** - [Project Wiki](https://github.com/yourusername/TaskMasterPro/wiki)
- **API Reference** - [Javadoc](https://yourusername.github.io/TaskMasterPro/)
- **Tutorials** - [YouTube Channel](https://youtube.com/yourchannel)

---

## **Danke!**

Vielen Dank für deinen Beitrag zu TaskMaster Pro! Jeder Beitrag hilft, die App besser zu machen.

**Happy Coding!** 

Wenn du Fragen hast, zögere nicht, dich zu melden!
