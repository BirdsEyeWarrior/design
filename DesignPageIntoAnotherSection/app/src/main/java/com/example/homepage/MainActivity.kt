package com.example.homepage

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SidebarLayout()
        }
    }
}

@Composable
fun SidebarLayout() {
    val context = LocalContext.current

    Row(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .width(140.dp)
                .fillMaxHeight()
                .background(Color(0xFF4A90A4))
                .padding(8.dp)
        ) {

            Button(
                onClick = {
                    Toast.makeText(context, "Study Spots clicked", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            ) {
                Text("Study Spots")
            }

            Button(
                onClick = {
                    Toast.makeText(context, "Campus clicked", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            ) {
                Text("Campus")
            }

            Button(
                onClick = {
                    Toast.makeText(context, "Quizzes clicked", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            ) {
                Text("Quizzes")
            }

            Button(
                onClick = {
                    Toast.makeText(context, "Extra clicked", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Extra")
            }
        }

        Box(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)
                .background(Color(0xFF5BA8C7))
        )
    }
}