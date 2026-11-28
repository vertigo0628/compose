package com.vertigo.compose.guides.session4

// Session 4 - Guide 02: UiState Pattern
// UiState is one data class that holds everything a screen needs to display
// (loading flag, list of items, error message).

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

// 1. Model and UiState data class
data class StudentModel(val name: String, val course: String)

data class StudentsUiState(
    val isLoading: Boolean = false,
    val students: List<StudentModel> = emptyList(),
    val error: String? = null
)

// 2. ViewModel holds and updates UiState
class StudentsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(StudentsUiState())
    val uiState: StateFlow<StudentsUiState> = _uiState.asStateFlow()

    private val sampleStudents = listOf(
        StudentModel("Amina Wanjiku", "Computer Science"),
        StudentModel("Brian Otieno", "Information Tech"),
        StudentModel("Cynthia Chebet", "Mathematics"),
        StudentModel("Daniel Mwangi", "Software Engineering"),
        StudentModel("Eunice Achieng", "Cybersecurity"),
        StudentModel("Felix Kiprop", "Data Science"),
        StudentModel("Grace Njeri", "Computer Science")
    )

    fun loadStudents() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            delay(2000)
            _uiState.update { it.copy(isLoading = false, students = sampleStudents) }
        }
    }

    fun clearStudents() {
        _uiState.update { StudentsUiState() }
    }
}

// 3. Composable reacts to UiState
@Composable
fun StudentsScreen(vm: StudentsViewModel = viewModel()) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { vm.loadStudents() },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                Text(text = "Load Students")
            }

            Button(
                onClick = { vm.clearStudents() },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                Text(text = "Clear")
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.error != null -> {
                    Text(
                        text = "Error: ${uiState.error}",
                        color = Color.Red,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                uiState.students.isEmpty() -> {
                    Text(
                        text = "No students yet. Tap Load.",
                        color = Color.Gray,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.students) { student ->
                            StudentListItem(student = student)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StudentListItem(student: StudentModel) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = student.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(
                text = student.course,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Empty State")
@Composable
fun PreviewEmptyUiState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "No students yet. Tap Load.", color = Color.Gray)
    }
}

@Preview(showBackground = true, name = "Loading State")
@Composable
fun PreviewLoadingUiState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true, name = "Success State", heightDp = 400)
@Composable
fun PreviewSuccessUiState() {
    val students = listOf(
        StudentModel("Amina Wanjiku", "Computer Science"),
        StudentModel("Brian Otieno", "Information Tech"),
        StudentModel("Cynthia Chebet", "Mathematics")
    )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(students) { StudentListItem(student = it) }
    }
}
