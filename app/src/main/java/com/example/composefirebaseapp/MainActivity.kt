package com.example.composefirebaseapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.FirebaseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this) // ✅ Inicializa Firebase

        setContent {
            StudentForm()
        }
    }
}

@Composable
fun StudentForm() {
    var name by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    val database = FirebaseDatabase.getInstance().getReference("students")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = grade,
            onValueChange = { grade = it },
            label = { Text("Grade") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (name.isNotEmpty() && grade.isNotEmpty()) {
                val id = database.push().key ?: ""
                val student = Student(id, name, grade)
                database.child(id).setValue(student)
            }
        }) {
            Text("Submit")
        }
    }
}

data class Student(
    val id: String = "",
    val name: String = "",
    val grade: String = ""
)
