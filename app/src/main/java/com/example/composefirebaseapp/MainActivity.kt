package com.example.composefirebaseapp

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UserForm()
        }
    }
}

@Composable
fun UserForm() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val context = LocalContext.current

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
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (name.isNotEmpty() && email.isNotEmpty()) {
                sendUserToAPI(name, email, context)
            } else {
                Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Submit")
        }
    }
}

fun sendUserToAPI(name: String, email: String, context: Context) {
    // ⚠️ IMPORTANTE: usa 10.0.2.2 si pruebas en el EMULADOR Android
    val url = "http://10.0.2.2:3000/users"

    val json = JSONObject().apply {
        put("name", name)
        put("email", email)
    }

    val requestQueue = Volley.newRequestQueue(context)
    val request = JsonObjectRequest(
        Request.Method.POST,
        url,
        json,
        { response ->
            Toast.makeText(context, "Usuario guardado correctamente", Toast.LENGTH_SHORT).show()
        },
        { error ->
            Toast.makeText(context, "Error al enviar: ${error.message}", Toast.LENGTH_SHORT).show()
        }
    )

    requestQueue.add(request)
}
