package com.vertigo.compose.guides.session4

// Session 4 - Guide 03: Repository Pattern
// The Repository sits between your ViewModel and data sources (API or database).
// ViewModel calls the Repository without needing to know where the data came from.
// Flow: Composable -> ViewModel -> Repository -> Data Source

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// 1. Model
data class Course(val title: String, val lecturer: String)

// 2. Repository
// Fetches data (simulated here with a delay).
class CourseRepository {

    suspend fun getCourses(): List<Course> {
        delay(2000)
        return listOf(
            Course("Jetpack Compose Basics", "Dr. Omondi"),
            Course("Kotlin for Android", "Prof. Wanjiku"),
            Course("Android Architecture", "Dr. Kamau"),
            Course("Room Database", "Ms. Chebet"),
            Course("REST APIs", "Dr. Njeri"),
            Course("Firebase Basics", "Prof. Achieng"),
            Course("UI Testing", "Dr. Kiprop")
        )
    }
}

// 3. UiState
data class CoursesUiState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val error: String? = null
)

// 4. ViewModel uses Repository
class CoursesViewModel(
    private val repository: CourseRepository = CourseRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CoursesUiState())
    val uiState: StateFlow<CoursesUiState> = _uiState.asStateFlow()

    fun loadCourses() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val courses = repository.getCourses()
                _uiState.update { it.copy(isLoading = false, courses = courses) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}

// 5. Composable
@Composable
fun CoursesScreen(vm: CoursesViewModel = viewModel()) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        Button(
            onClick = { vm.loadCourses() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            enabled = !uiState.isLoading
        ) {
            Text(text = if (uiState.isLoading) "Loading..." else "Load Courses")
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator()

                uiState.error != null -> {
                    Text(
                        text = "Failed: ${uiState.error}",
                        color = Color.Red,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                uiState.courses.isEmpty() -> {
                    Text(
                        text = "Tap Load Courses to begin.",
                        color = Color.Gray
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.courses) { course ->
                            CourseItem(course = course)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CourseItem(course: Course) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = course.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(
                text = course.lecturer,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Empty Courses")
@Composable
fun PreviewEmptyCourses() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Tap Load Courses to begin.", color = Color.Gray)
    }
}

@Preview(showBackground = true, name = "Courses Loaded", heightDp = 400)
@Composable
fun PreviewCoursesLoaded() {
    val courses = listOf(
        Course("Jetpack Compose Basics", "Dr. Omondi"),
        Course("Kotlin for Android", "Prof. Wanjiku"),
        Course("Android Architecture", "Dr. Kamau")
    )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(courses) { CourseItem(course = it) }
    }
}
