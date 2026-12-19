# To-Do List Application

A simple, command-line interface (CLI) to-do list application built in Kotlin.

## 🚀 Features

- **Add Tasks**: Create new tasks with titles
- **List Tasks**: View all tasks with completion status
- **Mark as Done**: Mark tasks as completed
- **Remove Tasks**: Delete tasks from the list
- **User-Friendly Interface**: Simple menu-driven interface with emojis

## 📁 Project Structure

```
todo/
├── src/
│   ├── main/kotlin/     # Main application code
│   └── test/kotlin/     # Test files
├── README.md            # This file
├── build.gradle         # Build configuration
└── gradle.properties    # Gradle properties
```

## 🛠️ How to Run

### Prerequisites
- Java 8 or higher
- Kotlin compiler

### Running the Application
```bash
# Navigate to the project directory
cd todo

# Run with Gradle
./gradlew run

# Or compile and run manually
kotlinc src/main/kotlin/Main.kt -include-runtime -d todo.jar
java -jar todo.jar
```

## 📖 Code Documentation

### Data Classes
- **Task**: Represents a single task with title and completion status

### Functions
- **main()**: Entry point with menu loop
- **addTask()**: Adds new tasks with validation
- **listTasks()**: Displays all tasks with status
- **markTaskAsDone()**: Marks tasks as completed
- **removeTask()**: Removes tasks from the list

## 🧪 Testing

The application includes comprehensive tests in `src/test/kotlin/main.kt`.

### Running Tests
```bash
./gradlew test
```

## 🔧 Potential Improvements

### 1. Data Persistence
- Save tasks to a file (JSON/CSV)
- Database integration (SQLite, H2)

### 2. Enhanced Features
- Task categories/tags
- Due dates and reminders
- Priority levels
- Task descriptions
- Search functionality

### 3. User Experience
- Better error handling
- Input validation
- Keyboard shortcuts
- Color-coded output

### 4. Architecture
- Separate concerns (UI, business logic, data)
- Dependency injection
- Configuration management

## 📚 Learning Resources

### Kotlin Basics
- [Kotlin Official Documentation](https://kotlinlang.org/docs/home.html)
- [Kotlin by Example](https://play.kotlinlang.org/byExample/overview)

### Kotlin Collections
- [Collections Overview](https://kotlinlang.org/docs/collections-overview.html)
- [List Operations](https://kotlinlang.org/docs/list-operations.html)

### Kotlin Functions
- [Functions](https://kotlinlang.org/docs/functions.html)
- [Lambda Expressions](https://kotlinlang.org/docs/lambdas.html)

### Best Practices
- [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- [Kotlin Style Guide](https://kotlinlang.org/docs/style-guide.html)

## 🎯 Next Steps

1. **Add Data Persistence**: Implement file-based storage
2. **Create Unit Tests**: Add comprehensive test coverage
3. **Add Configuration**: Make the app configurable
4. **Implement Search**: Add task search functionality
5. **Add Categories**: Organize tasks by categories

## 🤝 Contributing

Feel free to enhance this application by:
- Adding new features
- Improving error handling
- Enhancing the user interface
- Adding more comprehensive tests

## 📄 License

This project is open source and available under the MIT License. 