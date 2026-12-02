# TaskMate

A simple personal task management Android application built with Kotlin and Jetpack Compose.

## About the Project

TaskMate is a personal task management application that helps users organize and manage their daily tasks.

Users can create an account, log in, create tasks, and manage their personal task list.

This project is developed as a learning project to practice Android development using Kotlin and Jetpack Compose.

## Features

- User registration
- User login
- Create new tasks
- View task list
- Task details
- Task categories
- Task priorities
- Task due dates
- Save tasks locally using SharedPreferences

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- Navigation Compose
- SharedPreferences

## Project Structure

```text
app/
└── src/
    └── main/
        └── java/
            └── com/example/smallpersonaltaskapp/
                ├── data/
                ├── ui/
                │   ├── components/
                │   ├── docs/
                │   └── model/
                │   ├── reminder/
                │   ├── screen/
                │   ├── theme/
                ├── navigation/
                ├── viewmodel/
                └── MainActivity.kt
```

## Data Storage

TaskMate uses SharedPreferences to store user and task information locally on the device.

Task data is converted into JSON format before being saved.

## How to Run

1. Clone or download this project.
2. Open the project in Android Studio.
3. Wait for Gradle Sync to finish.
4. Start an Android emulator or connect an Android device.
5. Click the Run button.

##--------------------------------------------------
## Mynote and flow 
1. AddTaskScreen
    UI — ផ្នែកដែល User មើលឃើញ
    បង្ហាញ TextField, Category, Priority, Date, Time និង Save Button។
    ->ផ្ញើ Task ទៅ ViewModel

2. TaskViewModel
   Logic — គ្រប់គ្រងការងាររបស់ App
   ទទួល Task, បន្ថែម Task, គ្រប់គ្រង Task List និងប្រាប់ UI ឱ្យ Update។
    ->ស្នើឱ្យ Repository Save
    
3. TaskRepository
   Data access — ជាអ្នកទាក់ទងទៅកន្លែងរក្សាទុក
  ទទួលការស្នើសុំពី ViewModel ហើយហៅ TaskPreferences ដើម្បី Save ឬ Load។
    -> ហៅមុខងាររក្សាទុក
4. TaskPreferences
   Storage helper — ជាអ្នកធ្វើការជាមួយ SharedPreferences
    បម្លែង Task ទៅ JSON និង Save ឬ Load JSON ពី SharedPreferences។
5. SharedPreferences
   Local storage — កន្លែងរក្សាទុកទិន្នន័យនៅលើទូរស័ព្ទ
   រក្សាទុក Task ទោះបី User បិទ App ក៏ដោយ។

##--------------------------------------------------
## Learning Goals

- Understand Kotlin classes and data classes
- Learn Jetpack Compose UI development
- Understand navigation between screens
- Practice ViewModel and Repository architecture
- Learn local data storage
- Practice organizing an Android project

## Author

Developed as a beginner Android development project.
San Sreylen 12/1/2026
