


TaskPreference: ស្រទាប់ទាបបំផុត។ គ្រាន់តែអាន/សរសេរ SharedPreferences។ វាមិនដឹងអ្វីអំពី UI ទេ។
TaskRepository: ជាអ្នកកណ្តាល។ UI និង ViewModel មិនចាំបាច់ដឹងថាទិន្នន័យមកពី SharedPreferences ទេ។ ថ្ងៃក្រោយបើប្តូរទៅ Room គ្រាន់តែកែ Repository ប៉ុណ្ណោះ។
TaskViewModel: រក្សា State (បញ្ជី Task) ដែល UI មើល។ វាមិនបាត់ទិន្នន័យពេលអេក្រង់ rotate។
UI: បង្ហាញទិន្នន័យ ហើយប្រាប់ ViewModel ពេលអ្នកប្រើធ្វើអ្វីមួយ ។


Viewmodel only needs to tell Repository:
- Save tasks.
- Get tasks.
- Delete tasks.
- It doesn't need to know HOW Repository saves them.
//--------------------------------
1. Task (Model)
2. TaskPreference
3. TaskRepository
4. TaskViewModel
5. UI (Compose Screen)

//--------------------
private → អាចប្រើ _tasks តែក្នុង class នេះ។
val → មិនអាច assign _tasks ទៅ object ថ្មីបាន។
_tasks → ឈ្មោះ private variable។
MutableStateFlow → State ដែលអាច Update តម្លៃបាន។

