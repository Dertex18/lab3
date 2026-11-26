package com.example.projectmanager

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailsProjectScreen(
    projectId: Int,
    viewModel: ProjectViewModel,
    onBack: () -> Unit
) {
    // Шукаємо проект за ID; якщо його вже немає (видалено) - нічого не малюємо
    val project = viewModel.getProject(projectId) ?: return

    Scaffold(topBar = { BlueTopBar("Деталі проекту") }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Назва та опис
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(project.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text(project.description, color = Color.Gray)
                }
            }

            // Прогрес + слайдер
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Прогрес", fontSize = 12.sp, color = Color.Gray)
                    Text(
                        "${(project.progress * 100).toInt()}%",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Slider(
                        value = project.progress,
                        onValueChange = { viewModel.updateProgress(project.id, it) }
                    )
                }
            }

            // Видалити
            Button(
                onClick = {
                    viewModel.deleteProject(project.id)
                    onBack()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE53935)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Видалити")
            }

            // Назад
            OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Назад")
            }
        }
    }
}
