package com.example.lab1navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import com.example.lab1navigation.ui.theme.Lab1NavigationTheme

class MainActivity : ComponentActivity() {
    private val labViewModel: LabViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1NavigationTheme {
                Lab1NavigationApp(labViewModel)
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun Lab1NavigationApp(viewModel: LabViewModel = LabViewModel()) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.TASKS) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painter = painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            val screenModifier = Modifier.padding(innerPadding)
            when (currentDestination) {
                AppDestinations.TASKS -> TasksScreen(viewModel = viewModel, modifier = screenModifier)
                AppDestinations.NOTES -> NotesScreen(modifier = screenModifier)
                AppDestinations.INFO -> InfoScreen(modifier = screenModifier)
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    TASKS("Завдання", android.R.drawable.ic_menu_agenda),
    NOTES("Нотатки", android.R.drawable.ic_menu_edit),
    INFO("Інфо", android.R.drawable.ic_dialog_info),
}

// екран 1 вирівнювання по центру, делегат remember
@Composable
fun TasksScreen(viewModel: LabViewModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = viewModel.statusText,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { viewModel.completeTask() }) {
            Text("Оновити статус")
        }
    }
}

// екран 2 вирівнювання зверху зліва, великий шрифт, кнопка на всю ширину, rememberSaveable
@Composable
fun NotesScreen(modifier: Modifier = Modifier) {
    var noteText by rememberSaveable { mutableStateOf("Нотатка порожня") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = noteText,
            fontSize = 28.sp
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { noteText = "Запис збережено" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Зберегти запис", fontSize = 18.sp)
        }
    }
}

// екран 3 вирівнювання знизу справа, фіксований розмір кнопки
@Composable
fun InfoScreen(modifier: Modifier = Modifier) {
    var infoText by rememberSaveable { mutableStateOf("Лабораторна робота №1") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = infoText,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { infoText = "Розробник: студентка" },
            modifier = Modifier
                .width(220.dp)
                .height(56.dp)
        ) {
            Text("Показати автора")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    Lab1NavigationTheme {
        Lab1NavigationApp()
    }
}

class LabViewModel : ViewModel() {
    var statusText by mutableStateOf("Статус: очікує виконання")
        private set

    fun completeTask() {
        statusText = "Статус: виконано!"
    }
}