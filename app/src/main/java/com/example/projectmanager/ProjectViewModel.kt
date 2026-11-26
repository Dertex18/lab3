package com.example.projectmanager

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ProjectViewModel : ViewModel() {

    private var nextId = 4

    // Список проектів (Compose автоматично перемальовує екран при змінах)
    val projects = mutableStateListOf(
        Project(1, "Мобільний додаток", "iOS/Android розробка", 0.75f),
        Project(2, "Веб-сайт", "Корпоративний", 0.5f),
        Project(3, "База даних", "Дизайн та реалізація", 0.9f)
    )

    fun getProject(id: Int): Project? = projects.find { it.id == id }

    // Додавання
    fun addProject(name: String, description: String) {
        projects.add(Project(nextId++, name, description))
    }

    // Видалення
    fun deleteProject(id: Int) {
        projects.removeAll { it.id == id }
    }

    // Редагування прогресу
    fun updateProgress(id: Int, progress: Float) {
        val index = projects.indexOfFirst { it.id == id }
        if (index != -1) {
            projects[index] = projects[index].copy(progress = progress)
        }
    }
}
