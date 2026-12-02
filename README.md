# Small Personal Task App

A simple Android application that helps users manage their daily tasks. Users can add, view, update, and delete tasks while organizing them by category and priority.

## 📱 About the Project

**Small Personal Task App** is a personal task management application developed using Android Studio and Kotlin. The project is created for learning Android development, Jetpack Compose, and basic application architecture.

## 🛠️ Technologies Used

- **Kotlin** – Main programming language
- **Jetpack Compose** – Building the user interface
- **Material 3** – UI components and design
- **SharedPreferences** – Local data storage
- **StateFlow** – Managing and observing UI-related data
- **ViewModel** – Managing UI state and business logic
- **Repository Pattern** – Separating data operations from other layers
- **Android Studio** – Development environment

## ✨ Features

- Add new tasks
- View the task list
- Update existing tasks
- Delete tasks
- Organize tasks by category
- Set task priorities (Low, Medium, High)
- Store tasks locally on the device

## 📂 Project Structure

```text
app/
└── src/
    └── main/
        └── java/
            └── com/example/smallpersonaltaskapp/
                ├── data/
                │   ├── model/
                │   ├── repository/
                │   └── preferences/
                │
                ├── ui/
                │   ├── screen/
                │   ├── components/
                │   └── theme/
                │
                ├── viewmodel/
                │
                └── MainActivity.kt
```

*Note: This is an example structure. Adjust it to match your actual project folders.*

## 💾 Data Storage

The application uses **SharedPreferences** to save task information locally on the device.

The app also uses **StateFlow** to hold and observe task data so that the UI can update when the task list changes.

## 🚀 How to Run the Project

1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/SmallPersonalTaskApp.git
   ```

2. Open the project using Android Studio.
3. Wait for Gradle Sync to finish.
4. Connect an Android device or start an emulator.
5. Click **Run** to launch the application.

## 🎯 Learning Objectives

Through this project, I am practicing:

- Kotlin programming
- Android development
- Jetpack Compose UI
- State management with StateFlow
- ViewModel and Repository Pattern
- Local data storage with SharedPreferences
- Basic application architecture

## 👨‍💻 Developer

**San Sreylen**

- GitHub: https://github.com/SreylenSan9

---

*This project is developed for learning and practicing Android application development.*