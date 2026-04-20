package com.iu.taskmasterpro.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import com.iu.taskmasterpro.R
import com.iu.taskmasterpro.presentation.main.MainViewModel
import com.iu.taskmasterpro.data.model.Task
import java.text.SimpleDateFormat
import java.util.*
import java.util.Locale

/**
 * TaskMaster Pro - Moderne funktionale App mit echten Features
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    private val viewModel: MainViewModel by viewModels()
    private var isDarkMode by mutableStateOf(true)
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            MaterialTheme(
                colorScheme = if (isDarkMode) modernDarkColorScheme() else modernLightColorScheme(),
                typography = centuryGothicTypography()
            ) {
                TaskMasterProApp(viewModel = viewModel, isDarkMode = isDarkMode, onToggleDarkMode = { isDarkMode = !isDarkMode })
            }
        }
    }
}

// Professionelle Light Color Palette
fun modernLightColorScheme() = lightColorScheme(
    primary = Color(0xFF6750A4),        // Elegant Purple
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFEADDFF),
    onPrimaryContainer = Color(0xFF21005D),
    
    secondary = Color(0xFF625B71),        // Sophisticated Gray
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8DEF8),
    onSecondaryContainer = Color(0xFF1D192B),
    
    tertiary = Color(0xFF7D5260),        // Elegant Rose
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD8E4),
    onTertiaryContainer = Color(0xFF31111D),
    
    background = Color(0xFFFFFBFE),        // Clean White
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFBFE),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFE7E0EC),
    onSurfaceVariant = Color(0xFF49454F),
    
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF313033),
    inverseOnSurface = Color(0xFFF4EFF4),
    inversePrimary = Color(0xFFD0BCFF)
)

// Professionelle Dark Color Palette
fun modernDarkColorScheme() = darkColorScheme(
    primary = Color(0xFFD0BCFF),        // Soft Purple
    onPrimary = Color(0xFF371E73),
    primaryContainer = Color(0xFF4F378B),
    onPrimaryContainer = Color(0xFFEADDFF),
    
    secondary = Color(0xFFCCC2DC),        // Soft Gray
    onSecondary = Color(0xFF332D41),
    secondaryContainer = Color(0xFF494458),
    onSecondaryContainer = Color(0xFFE8DEF8),
    
    tertiary = Color(0xFFEFB8C8),        // Soft Rose
    onTertiary = Color(0xFF492532),
    tertiaryContainer = Color(0xFF633B48),
    onTertiaryContainer = Color(0xFFFFD8E4),
    
    background = Color(0xFF121212),        // Deep Dark
    onBackground = Color(0xFFE6E0E9),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE6E0E9),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    
    outline = Color(0xFF938F99),
    outlineVariant = Color(0xFF49454F),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE6E0E9),
    inverseOnSurface = Color(0xFF313033),
    inversePrimary = Color(0xFF6750A4)
)

// Century Gothic Typography
fun centuryGothicTypography() = Typography(
    displayLarge = Typography().displayLarge.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Light,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.5).sp
    ),
    displayMedium = Typography().displayMedium.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Light,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        letterSpacing = (-0.25).sp
    ),
    headlineLarge = Typography().headlineLarge.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = (-0.1).sp
    ),
    headlineMedium = Typography().headlineMedium.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 36.sp
    ),
    titleLarge = Typography().titleLarge.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.1).sp
    ),
    titleMedium = Typography().titleMedium.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyLarge = Typography().bodyLarge.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.1.sp
    ),
    bodyMedium = Typography().bodyMedium.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    bodySmall = Typography().bodySmall.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp
    ),
    labelLarge = Typography().labelLarge.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = Typography().labelMedium.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = Typography().labelSmall.copy(
        fontFamily = FontFamily.Default, // Century Gothic als System-Font
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.3.sp
    )
)

// Task Data Class
data class TaskItem(
    val id: String,
    val title: String,
    val description: String,
    val dueDate: Date?,
    val priority: TaskPriority,
    val category: TaskCategory,
    val isCompleted: Boolean,
    val createdAt: Date
)

/**
 * Task priority levels with display names and colors.
 * Follows clean code naming conventions with lowercase enum values.
 */
enum class TaskPriority(val displayName: String, val color: Color) {
    high("Hoch", Color(0xFFD32F2F)),        // Professional Red
    medium("Mittel", Color(0xFFFF9800)),     // Professional Orange  
    low("Niedrig", Color(0xFF4CAF50))        // Professional Green
}

/**
 * Task categories with display names and icons.
 * Follows clean code naming conventions with lowercase enum values.
 */
enum class TaskCategory(val displayName: String, val icon: ImageVector) {
    work("Arbeit", Icons.Default.Work),
    personal("Privat", Icons.Default.Person),
    shopping("Einkaufen", Icons.Default.ShoppingCart),
    study("Lernen", Icons.Default.School),
    health("Gesundheit", Icons.Default.Favorite)
}

@Composable
fun TaskMasterProApp(viewModel: MainViewModel, isDarkMode: Boolean, onToggleDarkMode: () -> Unit) {
    val navController = rememberNavController()
    
    // Mock data for demo purposes
    var tasks by remember {
        mutableStateOf(
            listOf(
                TaskItem(
                    id = "1",
                    title = "Präsentation vorbereiten",
                    description = "Foliensatz für Kundenmeeting fertigstellen",
                    dueDate = Calendar.getInstance().apply { 
                        add(Calendar.DAY_OF_MONTH, 2) 
                    }.time,
                    priority = TaskPriority.high,
                    category = TaskCategory.work,
                    isCompleted = false,
                    createdAt = Date()
                ),
                TaskItem(
                    id = "2",
                    title = "Einkaufen gehen",
                    description = "Milch, Brot, Gemüse",
                    dueDate = Calendar.getInstance().apply { 
                        add(Calendar.DAY_OF_MONTH, 1) 
                    }.time,
                    priority = TaskPriority.medium,
                    category = TaskCategory.shopping,
                    isCompleted = false,
                    createdAt = Date()
                ),
                TaskItem(
                    id = "3",
                    title = "Fitnessstudio",
                    description = "Krafttraining 45 Minuten",
                    dueDate = Calendar.getInstance().time,
                    priority = TaskPriority.low,
                    category = TaskCategory.health,
                    isCompleted = false,
                    createdAt = Date()
                )
            )
        )
    }
    var showSuccessMessage by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            ModernTopAppBar(
                onSettingsClick = { navController.navigate("settings") },
                onCalendarClick = { navController.navigate("calendar") },
                onToggleDarkMode = onToggleDarkMode,
                isDarkMode = isDarkMode
            )
        },
        floatingActionButton = {
            ModernFAB(onClick = { navController.navigate("create") })
        },
        snackbarHost = {
            if (showSuccessMessage) {
                ModernSnackbar(
                    message = "Aufgabe erfolgreich erstellt!",
                    onDismiss = { showSuccessMessage = false }
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "main",
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            composable("main") {
                ModernDashboardScreen(
                    tasks = tasks,
                    onTaskClick = { task -> navController.navigate("task_detail/${task.id}") },
                    onTaskComplete = { taskId ->
                        tasks = tasks.map { 
                            if (it.id == taskId) it.copy(isCompleted = !it.isCompleted) 
                            else it 
                        }
                    },
                    onNavigateToTasks = { navController.navigate("tasks") },
                    onNavigateToCalendar = { navController.navigate("calendar") },
                    onNavigateToCreateTask = { navController.navigate("create") }
                )
            }
            
            composable("tasks") {
                ModernTaskListScreen(
                    tasks = tasks,
                    onTaskClick = { task -> navController.navigate("task_detail/${task.id}") },
                    onTaskComplete = { taskId ->
                        tasks = tasks.map { 
                            if (it.id == taskId) it.copy(isCompleted = !it.isCompleted) 
                            else it 
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            
            composable("task_detail/{taskId}") {
                val taskId = it.arguments?.getString("taskId") ?: ""
                val task = tasks.find { it.id == taskId }
                task?.let {
                    ModernTaskDetailScreen(
                        task = it,
                        onBack = { navController.popBackStack() },
                        onEdit = { navController.navigate("edit/${it.id}") },
                        onDelete = { 
                            tasks = tasks.filter { it.id != taskId }
                            navController.popBackStack()
                        }
                    )
                }
            }
            
            composable("calendar") {
                ModernCalendarScreen(
                    tasks = tasks,
                    onBack = { navController.popBackStack() },
                    onTaskClick = { task -> navController.navigate("task_detail/${task.id}") }
                )
            }
            
            composable("settings") {
                ModernSettingsScreen(
                    onBack = { navController.popBackStack() },
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = onToggleDarkMode
                )
            }
            
            composable("create") {
                ModernCreateTaskScreen(
                    onTaskCreated = { newTask ->
                        tasks = tasks + newTask
                        showSuccessMessage = true
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            
            composable("edit/{taskId}") {
                val taskId = it.arguments?.getString("taskId") ?: ""
                val task = tasks.find { it.id == taskId }
                task?.let {
                    ModernEditTaskScreen(
                        task = it,
                        onTaskUpdated = { updatedTask ->
                            tasks = tasks.map { 
                                if (it.id == taskId) updatedTask 
                                else it 
                            }
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModernTopAppBar(
    onSettingsClick: () -> Unit,
    onCalendarClick: () -> Unit,
    onToggleDarkMode: () -> Unit,
    isDarkMode: Boolean
) {
    TopAppBar(
        title = { /* Kein Titel - nur Icons */ },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent, // Kein Hintergrund, kein roter Streifen
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
            actionIconContentColor = MaterialTheme.colorScheme.onSurface
        ),
        actions = {
            IconButton(onClick = onToggleDarkMode) {
                Icon(
                    if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                    contentDescription = if (isDarkMode) "Light Mode" else "Dark Mode"
                )
            }
            IconButton(onClick = onSettingsClick) {
                Icon(Icons.Default.Settings, contentDescription = "Einstellungen")
            }
            IconButton(onClick = onCalendarClick) {
                Icon(Icons.Default.CalendarToday, contentDescription = "Kalender")
            }
        }
    )
}

@Composable
fun ModernFAB(onClick: () -> Unit) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(16.dp),
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 8.dp,
            pressedElevation = 12.dp
        ),
        modifier = Modifier.size(56.dp)
    ) {
        Icon(
            Icons.Default.Add, 
            contentDescription = "Aufgabe hinzufügen",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun ModernSnackbar(
    message: String,
    onDismiss: () -> Unit
) {
    Snackbar(
        modifier = Modifier.padding(16.dp),
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(12.dp),
        action = {
            TextButton(onClick = onDismiss) {
                Text("OK", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) {
        Text(message)
    }
}

@Composable
fun ModernDashboardScreen(
    tasks: List<TaskItem>,
    onNavigateToTasks: () -> Unit,
    onNavigateToCalendar: () -> Unit,
    onNavigateToCreateTask: () -> Unit,
    onTaskClick: (TaskItem) -> Unit,
    onTaskComplete: (String) -> Unit
) {
    val todayTasks = tasks.filter { task ->
        task.dueDate?.let { date ->
            val today = Calendar.getInstance()
            val taskDate = Calendar.getInstance().apply { time = date }
            today.get(Calendar.YEAR) == taskDate.get(Calendar.YEAR) &&
            today.get(Calendar.DAY_OF_YEAR) == taskDate.get(Calendar.DAY_OF_YEAR)
        } ?: false
    }
    val upcomingTasks = tasks.filter { task ->
        task.dueDate?.let { date ->
            val today = Calendar.getInstance()
            val taskDate = Calendar.getInstance().apply { time = date }
            taskDate.after(today)
        } ?: false
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ModernQuickActionsSection(
                tasks = tasks,
                onNavigateToTasks = onNavigateToTasks,
                onNavigateToCalendar = onNavigateToCalendar,
                onNavigateToCreateTask = onNavigateToCreateTask
            )
        }
        
        if (todayTasks.isNotEmpty()) {
            item {
                ModernTaskSection(
                    title = "Heute",
                    tasks = todayTasks,
                    onTaskClick = onTaskClick,
                    onTaskComplete = onTaskComplete,
                    showAll = false
                )
            }
        }
        
        if (upcomingTasks.isNotEmpty()) {
            item {
                ModernTaskSection(
                    title = "Demnächst",
                    tasks = upcomingTasks.take(3),
                    onTaskClick = onTaskClick,
                    onTaskComplete = onTaskComplete,
                    showAll = true,
                    onShowAll = onNavigateToTasks
                )
            }
        }
    }
}

@Composable
fun ModernWelcomeSection(
    todayTaskCount: Int,
    upcomingTaskCount: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Willkommen zurück!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = SimpleDateFormat("EEEE, d. MMMM", Locale.getDefault()).format(Date()),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(20.dp))
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                ModernStatCard(
                    icon = Icons.Default.Today,
                    label = "Heute",
                    value = todayTaskCount.toString(),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                ModernStatCard(
                    icon = Icons.Default.Upcoming,
                    label = "Demnächst",
                    value = upcomingTaskCount.toString(),
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun ModernStatCard(
    icon: ImageVector,
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f) // Mehr Deckkraft für besseren Kontrast
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.height(80.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = color.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun ModernQuickActionsSection(
    tasks: List<TaskItem>,
    onNavigateToTasks: () -> Unit,
    onNavigateToCalendar: () -> Unit,
    onNavigateToCreateTask: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ModernActionCard(
            icon = Icons.Default.List,
            title = "Alle",
            subtitle = "${tasks.size}",
            color = MaterialTheme.colorScheme.primary,
            onClick = onNavigateToTasks,
            modifier = Modifier.weight(1f)
        )
        
        ModernActionCard(
            icon = Icons.Default.CalendarToday,
            title = "Heute",
            subtitle = "${tasks.count { task -> 
    task.dueDate?.let { date ->
        val today = Calendar.getInstance()
        val taskDate = Calendar.getInstance().apply { time = date }
        today.get(Calendar.YEAR) == taskDate.get(Calendar.YEAR) &&
        today.get(Calendar.DAY_OF_YEAR) == taskDate.get(Calendar.DAY_OF_YEAR)
    } ?: false 
}}",
            color = MaterialTheme.colorScheme.secondary,
            onClick = onNavigateToCalendar,
            modifier = Modifier.weight(1f)
        )
        
        ModernActionCard(
            icon = Icons.Default.Add,
            title = "Neu",
            subtitle = "+",
            color = MaterialTheme.colorScheme.tertiary,
            onClick = onNavigateToCreateTask,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ModernActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(80.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = color,
                fontWeight = FontWeight.Bold,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun ModernTaskSection(
    title: String,
    tasks: List<TaskItem>,
    onTaskClick: (TaskItem) -> Unit,
    onTaskComplete: (String) -> Unit,
    showAll: Boolean = false,
    onShowAll: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                if (showAll && onShowAll != null) {
                    TextButton(onClick = onShowAll) {
                        Text(
                            text = "Alle anzeigen",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            tasks.forEach { task ->
                ModernTaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onTaskComplete = onTaskComplete
                )
                if (task != tasks.last()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Divider(
                        modifier = Modifier.padding(horizontal = 8.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                    )
                }
            }
        }
    }
}

@Composable
fun ModernTaskItem(
    task: TaskItem,
    onTaskClick: (TaskItem) -> Unit,
    onTaskComplete: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onTaskClick(task) },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Priority Indicator
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .background(task.priority.color, CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
                if (task.description.isNotEmpty()) {
                    Text(
                        text = task.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        maxLines = 1
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        task.category.icon,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = task.category.displayName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (task.dueDate != null) {
                        Icon(
                            Icons.Default.Schedule,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Text(
                            text = SimpleDateFormat("dd.MM.", Locale.getDefault()).format(task.dueDate),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        )
                    }
                }
            }
            
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onTaskComplete(task.id) },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.outline
                )
            )
        }
    }
}

// Modern Screens
@Composable
fun ModernTaskListScreen(
    tasks: List<TaskItem>,
    onTaskClick: (TaskItem) -> Unit,
    onTaskComplete: (String) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = "Alle Aufgaben",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks) { task ->
                ModernTaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onTaskComplete = onTaskComplete
                )
            }
        }
    }
}

@Composable
fun ModernTaskDetailScreen(
    task: TaskItem,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Bearbeiten",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Löschen",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                if (task.description.isNotEmpty()) {
                    Text(
                        text = "Beschreibung",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = task.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Priorität",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = task.priority.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = task.priority.color
                        )
                    }
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Kategorie",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = task.category.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                
                if (task.dueDate != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Fälligkeitsdatum",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = SimpleDateFormat("EEEE, d. MMMM yyyy, HH:mm", Locale.getDefault()).format(task.dueDate),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun ModernCalendarScreen(
    tasks: List<TaskItem>,
    onBack: () -> Unit,
    onTaskClick: (TaskItem) -> Unit
) {
    var currentMonth by remember { mutableStateOf(Calendar.getInstance().get(Calendar.MONTH)) }
    var currentYear by remember { mutableStateOf(Calendar.getInstance().get(Calendar.YEAR)) }
    var selectedDate by remember { mutableStateOf<Date?>(null) }
    val calendar = Calendar.getInstance().apply {
        set(Calendar.MONTH, currentMonth)
        set(Calendar.YEAR, currentYear)
    }
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    
    // Group tasks by date
    val tasksByDate = tasks.filter { it.dueDate != null }
        .groupBy { task ->
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(task.dueDate!!)
        }
    
    fun previousMonth() {
        currentMonth = if (currentMonth == 0) 11 else currentMonth - 1
        currentYear = if (currentMonth == 0) currentYear - 1 else currentYear
        selectedDate = null
    }
    
    fun nextMonth() {
        currentMonth = if (currentMonth == 11) 0 else currentMonth + 1
        currentYear = if (currentMonth == 11) currentYear + 1 else currentYear
        selectedDate = null
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = "Kalender",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Month Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { previousMonth() }) {
                        Icon(
                            Icons.Default.KeyboardArrowLeft,
                            contentDescription = "Vorheriger Monat",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = SimpleDateFormat("MMMM yyyy", Locale.GERMAN).format(calendar.time),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = { nextMonth() }) {
                        Icon(
                            Icons.Default.KeyboardArrowRight,
                            contentDescription = "Nächster Monat",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                
                // Calendar Grid
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Weekday headers
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        listOf("Mo", "Di", "Mi", "Do", "Fr", "Sa", "So").forEach { day ->
                            Text(
                                text = day,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    
                    // Calendar days
                    val firstDayOfMonth = Calendar.getInstance().apply {
                        set(Calendar.YEAR, currentYear)
                        set(Calendar.MONTH, currentMonth)
                        set(Calendar.DAY_OF_MONTH, 1)
                    }
                    val firstDayOfWeek = firstDayOfMonth.get(Calendar.DAY_OF_WEEK)
                    val startOffset = if (firstDayOfWeek == Calendar.MONDAY) 0 else (8 - firstDayOfWeek)
                    
                    // Empty cells for alignment
                    if (startOffset > 0) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            repeat(startOffset) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .padding(4.dp)
                                )
                            }
                        }
                    }
                    
                    // Days of month in weeks
                    val weeks = (startOffset + daysInMonth) / 7
                    repeat(weeks + 1) { weekIndex ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            repeat(7) { dayIndex ->
                                val dayNumber = weekIndex * 7 + dayIndex - startOffset + 1
                                val dateKey = String.format("%04d-%02d-%02d", currentYear, currentMonth + 1, dayNumber)
                                val dayTasks = tasksByDate[dateKey] ?: emptyList()
                                
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .padding(2.dp)
                                        .background(
                                            when {
                                                selectedDate != null && dayNumber > 0 && dayNumber <= daysInMonth -> {
                                                    val selectedCalendar = Calendar.getInstance().apply { time = selectedDate!! }
                                                    val isSameDay = (selectedCalendar.get(Calendar.DAY_OF_MONTH) == dayNumber &&
                                                                   selectedCalendar.get(Calendar.MONTH) == currentMonth &&
                                                                   selectedCalendar.get(Calendar.YEAR) == currentYear)
                                                    if (isSameDay) MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                                                    else Color.Transparent
                                                }
                                                dayTasks.isNotEmpty() -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                                else -> Color.Transparent
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable(enabled = dayNumber > 0 && dayNumber <= daysInMonth) {
                                            val clickedDate = Calendar.getInstance().apply {
                                                set(Calendar.YEAR, currentYear)
                                                set(Calendar.MONTH, currentMonth)
                                                set(Calendar.DAY_OF_MONTH, dayNumber)
                                            }.time
                                            selectedDate = clickedDate
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (dayNumber > 0 && dayNumber <= daysInMonth) {
                                        Text(
                                            text = dayNumber.toString(),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = when {
                                                selectedDate != null -> {
                                                    val selectedCalendar = Calendar.getInstance().apply { time = selectedDate!! }
                                                    val isSameDay = (selectedCalendar.get(Calendar.DAY_OF_MONTH) == dayNumber &&
                                                                   selectedCalendar.get(Calendar.MONTH) == currentMonth &&
                                                                   selectedCalendar.get(Calendar.YEAR) == currentYear)
                                                    if (isSameDay) MaterialTheme.colorScheme.primary
                                                    else if (dayTasks.isNotEmpty()) MaterialTheme.colorScheme.primary 
                                                    else MaterialTheme.colorScheme.onSurface
                                                }
                                                dayTasks.isNotEmpty() -> MaterialTheme.colorScheme.primary 
                                                else -> MaterialTheme.colorScheme.onSurface
                                            },
                                            fontWeight = when {
                                                selectedDate != null -> {
                                                    val selectedCalendar = Calendar.getInstance().apply { time = selectedDate!! }
                                                    val isSameDay = (selectedCalendar.get(Calendar.DAY_OF_MONTH) == dayNumber &&
                                                                   selectedCalendar.get(Calendar.MONTH) == currentMonth &&
                                                                   selectedCalendar.get(Calendar.YEAR) == currentYear)
                                                    if (isSameDay) FontWeight.Bold else FontWeight.Normal
                                                }
                                                dayTasks.isNotEmpty() -> FontWeight.Bold 
                                                else -> FontWeight.Normal
                                            },
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                
                // Tasks for selected month or selected date
                if (tasks.isNotEmpty()) {
                    Divider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                    )
                    
                    val displayTasks = if (selectedDate != null) {
                        tasks.filter { task ->
                            task.dueDate?.let { dueDate ->
                                val taskCalendar = Calendar.getInstance().apply { time = dueDate }
                                val selectedCalendar = Calendar.getInstance().apply { time = selectedDate!! }
                                taskCalendar.get(Calendar.DAY_OF_MONTH) == selectedCalendar.get(Calendar.DAY_OF_MONTH) &&
                                taskCalendar.get(Calendar.MONTH) == selectedCalendar.get(Calendar.MONTH) &&
                                taskCalendar.get(Calendar.YEAR) == selectedCalendar.get(Calendar.YEAR)
                            } == true
                        }
                    } else {
                        tasks.filter { task ->
                            task.dueDate?.let { dueDate ->
                                val taskCalendar = Calendar.getInstance().apply { time = dueDate }
                                taskCalendar.get(Calendar.MONTH) == currentMonth && 
                                taskCalendar.get(Calendar.YEAR) == currentYear
                            } == true
                        }
                    }
                    
                    val title = if (selectedDate != null) {
                        SimpleDateFormat("dd. MMMM yyyy", Locale.GERMAN).format(selectedDate!!)
                    } else {
                        SimpleDateFormat("MMMM yyyy", Locale.GERMAN).format(calendar.time)
                    }
                    
                    Text(
                        text = if (displayTasks.isNotEmpty()) "Aufgaben am $title" else "Keine Aufgaben am $title",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    
                    if (displayTasks.isNotEmpty()) {
                        displayTasks.forEach { task ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ),
                                shape = RoundedCornerShape(12.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp)
                                        .clickable { onTaskClick(task) },
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = task.title,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = SimpleDateFormat("dd. MMMM", Locale.GERMAN).format(task.dueDate ?: Date()),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                        )
                                    }
                                    Icon(
                                        task.category.icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModernSettingsScreen(
    onBack: () -> Unit,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    var notifications by remember { mutableStateOf(true) }
    var autoSync by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = "Einstellungen",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Dark Mode Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dark Mode",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Warme Farbpalette aktivieren",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = { onToggleDarkMode() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            uncheckedThumbColor = MaterialTheme.colorScheme.outline,
                            uncheckedTrackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )
                    )
                }
                
                Divider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                
                // Notifications Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Benachrichtigungen",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Erinnerungen für Aufgaben aktivieren",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    Switch(
                        checked = notifications,
                        onCheckedChange = { notifications = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            uncheckedThumbColor = MaterialTheme.colorScheme.outline,
                            uncheckedTrackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )
                    )
                }
                
                Divider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                )
                
                // Auto Sync Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Automatische Synchronisation",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Aufgaben automatisch synchronisieren",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    Switch(
                        checked = autoSync,
                        onCheckedChange = { autoSync = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            uncheckedThumbColor = MaterialTheme.colorScheme.outline,
                            uncheckedTrackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun ModernCreateTaskScreen(
    onTaskCreated: (TaskItem) -> Unit,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedPriority by remember { mutableStateOf(TaskPriority.medium) }
    var selectedCategory by remember { mutableStateOf(TaskCategory.work) }
    var selectedDate by remember { mutableStateOf<Date?>(null) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Professioneller Zurück-Button
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 2.dp,
                    pressedElevation = 4.dp
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .width(80.dp)
                    .height(48.dp)
            ) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = "Neue Aufgabe",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            // Professioneller Erstellen-Button
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        val newTask = TaskItem(
                            id = UUID.randomUUID().toString(),
                            title = title,
                            description = description,
                            dueDate = selectedDate,
                            priority = selectedPriority,
                            category = selectedCategory,
                            isCompleted = false,
                            createdAt = Date()
                        )
                        onTaskCreated(newTask)
                    }
                },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                    disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .width(120.dp)
                    .height(48.dp)
            ) {
                Text(
                    text = "Erstellen",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Title
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Titel") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                
                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Beschreibung") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    maxLines = 3
                )
                
                // Priority
                Text(
                    text = "Priorität",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TaskPriority.values().forEach { priority ->
                        FilterChip(
                            onClick = { selectedPriority = priority },
                            label = { Text(priority.displayName) },
                            selected = selectedPriority == priority,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = priority.color.copy(alpha = 0.2f),
                                selectedLabelColor = priority.color
                            )
                        )
                    }
                }
                
                // Category - Erste Reihe: 3 Kategorien
                Text(
                    text = "Kategorie",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val firstRowCategories = listOf(TaskCategory.work, TaskCategory.personal, TaskCategory.shopping)
                    firstRowCategories.forEach { category ->
                        FilterChip(
                            onClick = { selectedCategory = category },
                            label = { 
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        category.icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(category.displayName)
                                }
                            },
                            selected = selectedCategory == category,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Zweite Reihe: 2 Kategorien
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val secondRowCategories = listOf(TaskCategory.study, TaskCategory.health)
                    secondRowCategories.forEach { category ->
                        FilterChip(
                            onClick = { selectedCategory = category },
                            label = { 
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        category.icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(category.displayName)
                                }
                            },
                            selected = selectedCategory == category,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                // Due Date
                Text(
                    text = "Fälligkeitsdatum",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = selectedDate?.let { 
                        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(it) 
                    } ?: "",
                    onValueChange = { },
                    label = { Text("Datum auswählen") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    readOnly = true,
                    trailingIcon = {
                        IconButton(
                            onClick = { 
                                // DatePicker Dialog würde hier implementiert werden
                                selectedDate = Calendar.getInstance().apply { 
                                    add(Calendar.DAY_OF_MONTH, 1) 
                                }.time
                            }
                        ) {
                            Icon(Icons.Default.CalendarToday, contentDescription = "Datum auswählen")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ModernEditTaskScreen(
    task: TaskItem,
    onTaskUpdated: (TaskItem) -> Unit,
    onBack: () -> Unit
) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description) }
    var selectedPriority by remember { mutableStateOf(task.priority) }
    var selectedCategory by remember { mutableStateOf(task.category) }
    var selectedDate by remember { mutableStateOf(task.dueDate) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Zurück",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = "Aufgabe bearbeiten",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            // Professioneller Speichern-Button
            Button(
                onClick = {
                    val updatedTask = task.copy(
                        title = title,
                        description = description,
                        dueDate = selectedDate,
                        priority = selectedPriority,
                        category = selectedCategory
                    )
                    onTaskUpdated(updatedTask)
                },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                    disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .width(120.dp)
                    .height(48.dp)
            ) {
                Text(
                    text = "Speichern",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Title
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Titel") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                
                // Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Beschreibung") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    maxLines = 3
                )
                
                // Priority
                Text(
                    text = "Priorität",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TaskPriority.values().forEach { priority ->
                        FilterChip(
                            onClick = { selectedPriority = priority },
                            label = { Text(priority.displayName) },
                            selected = selectedPriority == priority,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = priority.color.copy(alpha = 0.2f),
                                selectedLabelColor = priority.color
                            )
                        )
                    }
                }
                
                // Category - Erste Reihe: 3 Kategorien
                Text(
                    text = "Kategorie",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val firstRowCategories = listOf(TaskCategory.work, TaskCategory.personal, TaskCategory.shopping)
                    firstRowCategories.forEach { category ->
                        FilterChip(
                            onClick = { selectedCategory = category },
                            label = { 
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        category.icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(category.displayName)
                                }
                            },
                            selected = selectedCategory == category,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Zweite Reihe: 2 Kategorien
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val secondRowCategories = listOf(TaskCategory.study, TaskCategory.health)
                    secondRowCategories.forEach { category ->
                        FilterChip(
                            onClick = { selectedCategory = category },
                            label = { 
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        category.icon,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(category.displayName)
                                }
                            },
                            selected = selectedCategory == category,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                selectedLabelColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                // Due Date
                Text(
                    text = "Fälligkeitsdatum",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                OutlinedTextField(
                    value = selectedDate?.let { 
                        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(it) 
                    } ?: "",
                    onValueChange = { },
                    label = { Text("Datum auswählen") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    readOnly = true,
                    trailingIcon = {
                        IconButton(
                            onClick = { 
                                // DatePicker Dialog würde hier implementiert werden
                                selectedDate = Calendar.getInstance().apply { 
                                    add(Calendar.DAY_OF_MONTH, 1) 
                                }.time
                            }
                        ) {
                            Icon(Icons.Default.CalendarToday, contentDescription = "Datum auswählen")
                        }
                    }
                )
            }
        }
    }
}
