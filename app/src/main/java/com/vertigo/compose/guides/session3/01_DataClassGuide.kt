package com.vertigo.compose.guides.session3

// Session 3 - Guide 01: Data Classes
// A data class holds data like a Student, User, or Product.
// Kotlin automatically creates equals(), copy(), and toString() for you.

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Defining a data class
data class Student(
    val name: String,
    val course: String,
    val year: Int
)

// 2. Creating instances and using copy()
fun studentExamples() {
    val amina = Student(name = "Amina Wanjiku", course = "Computer Science", year = 2)
    // copy() creates a new object with only the specified fields changed
    val aminaYear3 = amina.copy(year = 3)
    println(amina)
    println(aminaYear3)
}

// 3. List of data class objects
val sampleStudents = listOf(
    Student("Amina Wanjiku", "Computer Science", 2),
    Student("Brian Otieno", "Information Tech", 3),
    Student("Cynthia Chebet", "Mathematics", 1),
    Student("Daniel Mwangi", "Software Engineering", 2),
    Student("Eunice Achieng", "Cybersecurity", 4)
)

// 4. Displaying a data class in a Composable
@Composable
fun StudentCard(student: Student) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        elevation = CardDefaults.elevatedCardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = student.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = "${student.course} - Year ${student.year}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

// 5. LazyColumn with a list of data classes
@Composable
fun StudentList() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        items(sampleStudents) { student ->
            StudentCard(student = student)
        }
    }
}

// 6. Nested data classes
data class Address(
    val town: String,
    val county: String
)

data class User(
    val name: String,
    val email: String,
    val address: Address
)

@Composable
fun UserCard(user: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = user.email, style = MaterialTheme.typography.bodySmall)
            Text(
                text = "${user.address.town}, ${user.address.county}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

// Previews

@Preview(showBackground = true, name = "Single Student Card")
@Composable
fun PreviewStudentCard() = StudentCard(student = sampleStudents.first())

@Preview(showBackground = true, name = "Student List", heightDp = 450)
@Composable
fun PreviewStudentList() = StudentList()

@Preview(showBackground = true, name = "Nested Data Class Card")
@Composable
fun PreviewUserCard() = UserCard(
    user = User(
        name = "Felix Kiprop",
        email = "felix@example.com",
        address = Address(town = "Eldoret", county = "Uasin Gishu")
    )
)
