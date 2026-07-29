package com.example.daftarmahasiswa.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.daftarmahasiswa.data.Student
import com.example.daftarmahasiswa.data.StudentData
import com.example.daftarmahasiswa.screens.AddStudentScreen
import com.example.daftarmahasiswa.screens.DetailScreen
import com.example.daftarmahasiswa.screens.EditStudentScreen
import com.example.daftarmahasiswa.screens.HomeScreen
import com.example.daftarmahasiswa.ui.theme.DaftarMahasiswaTheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.saveable.rememberSaveable

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{studentId}"
    const val ADD_STUDENT = "add_student"
    const val EDIT_STUDENT = "edit/{studentId}"

    fun detailRoute(studentId: Int) = "detail/$studentId"
    fun editRoute(studentId: Int) = "edit/$studentId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // ── TUGAS 5: Dark Mode Toggle ──
    val systemTheme = isSystemInDarkTheme()
    var isDarkMode by rememberSaveable { mutableStateOf(systemTheme) }

    var students by remember {
        mutableStateOf(StudentData.getAll())
    }

    DaftarMahasiswaTheme(darkTheme = isDarkMode) {
        NavHost(
            navController = navController,
            startDestination = Routes.HOME
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    students = students,
                    isDarkMode = isDarkMode,
                    onThemeToggle = { isDarkMode = it },
                    onStudentClick = { studentId ->
                        navController.navigate(Routes.detailRoute(studentId))
                    },
                    onAddClick = {
                        navController.navigate(Routes.ADD_STUDENT)
                    }
                )
            }

            composable(
                route = Routes.DETAIL,
                arguments = listOf(
                    navArgument("studentId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val studentId = backStackEntry.arguments?.getInt("studentId") ?: 0
                val student = students.find { it.id == studentId }

                DetailScreen(
                    student = student,
                    onBack = { navController.popBackStack() },
                    onEdit = { id ->
                        navController.navigate(Routes.editRoute(id))
                    },
                    onDelete = { id ->
                        // ── TUGAS 2: Hapus Mahasiswa ──
                        StudentData.delete(id)
                        students = StudentData.getAll()
                        navController.popBackStack()
                    }
                )
            }

            composable(Routes.ADD_STUDENT) {
                AddStudentScreen(
                    onSave = { newStudent ->
                        StudentData.add(newStudent)
                        students = StudentData.getAll()
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() },
                    nextId = StudentData.getNextId()
                )
            }

            // ── TUGAS 1: Halaman Edit ──
            composable(
                route = Routes.EDIT_STUDENT,
                arguments = listOf(
                    navArgument("studentId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val studentId = backStackEntry.arguments?.getInt("studentId") ?: 0
                val student = students.find { it.id == studentId }

                if (student != null) {
                    EditStudentScreen(
                        student = student,
                        onSave = { updatedStudent ->
                            StudentData.update(updatedStudent)
                            students = StudentData.getAll()
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
