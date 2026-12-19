# Kotlin Learning Journey & Practice Projects

A collection of Kotlin exercises and small applications I built while learning the language. The repository follows my progress from basic syntax to object-oriented programming, collections, functional programming, algorithms, coroutines, file handling, testing, and an Android To-Do application structure.

These projects are practice work. They are kept as a record of what I explored, what I understood by implementing it, and what I still need to improve. Each project folder is independent and may contain its own `main()` function, so examples should be opened and run separately.

---

## Learning roadmap

| Stage | Topics explored | Practical examples |
|---|---|---|
| 1. Kotlin basics | `main()`, output, variables, types, string templates | Welcome program, basic variables, string interpolation |
| 2. Program flow | `if`, `when`, `for`, `while`, ranges, `break`, `continue` | Traffic-light examples, loops, number guessing game |
| 3. Functions and input | Parameters, return types, console input, safe parsing | Sum/area functions, salary exercise, interactive programs |
| 4. Collections | Lists, mutable lists, arrays, maps, pairs | Shape list, juice menu, array exercises |
| 5. Functional Kotlin | Lambdas, `map`, `filter`, `forEach`, `let` | Positive/negative filtering, transformations, average and palindrome checks |
| 6. Object-oriented Kotlin | Classes, objects, data classes, enums, inheritance, interfaces, abstract classes | Car, smart device, contact, vehicle and bank-account examples |
| 7. Problem solving | Searching, counting, reversing, duplicate removal, prime and palindrome checks, recursion | Array exercises and number programs |
| 8. Asynchronous work | Coroutines, `suspend`, `runBlocking`, `delay` | Simulated API request |
| 9. Applications | CLI menus, task management, file storage, Android architecture | Console and Android To-Do projects |

---

## Concepts and what I learned

The definitions below explain each concept briefly. The learning notes connect the concept to the examples in this repository rather than treating them as unrelated theory.

### 1. Kotlin program structure, variables and data types

**Definition:** A Kotlin program is commonly started from a `main()` function. Variables store values. `val` creates a read-only reference, while `var` allows reassignment. Kotlin can infer a variable's type or accept an explicitly declared type such as `Int`, `String`, `Boolean`, or `Double`.

**What I learned:**
- I learned to create an entry point with `fun main()` and display output using `print()` and `println()`.
- I practised declaring values with `val` and changing values with `var`.
- I used explicit types such as `val d: Int = 367` and `val e: String = "hello"` in `kotlin_fundamental/src/basic.kt`.
- I learned that the type name is written with an uppercase first letter, for example `Int` and `String`.

**Examples:** `kotlin_fundamental/src/1st program.kt`, `basic.kt`, `welcom_back/src/Main.kt`.

### 2. String templates and ranges

**Definition:** String templates insert values into strings. `$name` inserts a variable, while `${expression}` evaluates an expression. Ranges represent sequences of values, such as `1..5` or `5 downTo 1`.

**What I learned:**
- I used `$e$d` to combine variables and `${str * str1}` to calculate an expression inside a string.
- I practised creating ascending and descending ranges.
- I learned that string matching is exact: a value containing extra spaces, such as `"Amber  "`, does not match `"Amber"` in a `when` branch unless it is trimmed first.

**Examples:** `string_interpolation/src/Main.kt`, `welcom_back/string_interpolation.kt`, `demo/src/main/kotlin/Main.kt`.

### 3. Conditional statements and `when`

**Definition:** `if` chooses a path based on a Boolean condition. In Kotlin, `if` can also return a value. `when` selects a matching branch and is commonly used instead of a traditional `switch` statement.

**What I learned:**
- I used `if (a < b) a else b` to return the smaller value.
- I assigned a value to a variable through an `if/else` block.
- I used `when` with individual values, multiple comma-separated values, and an `else` branch.
- I applied these ideas to traffic-light messages and a simple prime-number classification example.

**Examples:** `kotlin_fundamental/src/controlled_flow.kt`, `demo/src/main/kotlin/Main.kt`, `welcom_back/src/Main.kt`.

### 4. Loops and program control

**Definition:** Loops repeat a block of code. Kotlin supports `for` and `while` loops. `break` exits a loop, while `continue` skips the current iteration and proceeds to the next one.

**What I learned:**
- I used `for (number in 1..5)` to iterate through a numeric range.
- I iterated through a list of T-shirt sizes and printed each value.
- I used a `while (true)` loop to keep a menu or guessing game running until the user chooses to exit or finds the answer.
- I used `continue` for invalid input and `break` to leave a loop when the correct number is guessed.
- I explored nested loops, although the two files under `string_interpolation/` still contain an undefined range start variable and need correction.

**Examples:** `kotlin_fundamental/src/loops.kt`, `random_number_generator/src/Main.kt`, `Todo_list/src/Main.kt`.

### 5. Functions, parameters and return values

**Definition:** A function is a reusable block of code declared with `fun`. Parameters pass data into it, and a return type describes the value it gives back. A function with no meaningful return value normally returns `Unit`.

**What I learned:**
- I created a function with no parameters (`hello()`), and a function that accepts two integers and returns their sum (`sum(x, y)`).
- I separated task operations into functions such as `addTask`, `listTasks`, `markTaskAsDone`, and `removeTask`.
- I learned to pass a mutable list into functions when the function must change it, and a read-only `List` when it only needs to display data.
- I used `Pair<Int, Int>` to return two values from one function and destructuring to store them in separate variables.

**Examples:** `kotlin_fundamental/src/functions.kt`, `welcom_back/function.kt`, `list/src/Main.kt`, `list/src/count_even_odd.kt`.

### 6. User input and conversion

**Definition:** Console input functions read text entered by a user. Conversion functions turn that text into another type. Nullable input and safe conversion methods help prevent invalid input from crashing a program.

**What I learned:**
- I used `readln()` to read a required string and `readLine()` in examples where the result may be null.
- I used `toIntOrNull()` to handle input that cannot be converted to an integer.
- I practised trimming and validating text before adding it as a task.
- I learned that `toInt()` can throw an exception for non-numeric input, so safe conversion is preferable when input is uncertain.

**Examples:** `kotlin_fundamental/src/user_ijnput.kt`, `random_number_generator/src/Main.kt`, `todo/src/main/kotlin/Main.kt`.

### 7. Collections: lists, arrays and maps

**Definition:** Collections group values. A `List` is read-only through its interface, a `MutableList` supports changes, an array stores indexed values, and a `Map` stores key-value pairs. Kotlin also provides typed arrays such as `IntArray`.

**What I learned:**
- I created lists with `listOf()` and accessed elements using indexes such as `shapes[0]`.
- I used `count()` and loops to work with collections.
- I created `mutableListOf<Task>()` to add, update and remove tasks.
- I explored `mapOf()` for a read-only juice menu and `mutableMapOf()` for a map that can be changed.
- I used `IntArray` for algorithm exercises and learned that indexes begin at zero.

**Examples:** `kotlin_fundamental/src/collections.kt`, `map.kt`, `loops.kt`, `list/src/`.

### 8. Lambdas and higher-order functions

**Definition:** A lambda is an anonymous function that can be stored in a variable or passed to another function. A higher-order function accepts a function as an argument or returns a function. Kotlin collection operations such as `filter`, `map`, and `forEach` use this approach.

**What I learned:**
- I wrote lambdas such as `{ x -> x > 0 }` to describe a condition.
- I used `filter` to select positive numbers, negative numbers, even numbers, and words beginning with a chosen letter.
- I used `map` to transform numbers (for example, multiplying each value by two or three) and convert task titles to uppercase.
- I stored a lambda in a variable with a function type, such as `(Int, Int) -> Int` for addition.
- I used `it` when a lambda has one implicit parameter, and `let` to work with a transformed value.
- I learned that `map` transforms every element in the source collection; it does not filter the list. To transform only selected elements, I need to filter first or combine the operations.

**Examples:** `kotlin_fundamental/src/lamda.kt`, `lamdaf_functions.kt`, `kotlin_fundamentals-9-21/src/todo_function.kt`, `lambda_file/src/Main.kt`.

### 9. Null safety

**Definition:** Kotlin distinguishes nullable types from non-null types. A type followed by `?`, such as `String?`, can contain `null`. The safe-call operator `?.` avoids accessing a value when it is null, and the Elvis operator `?:` supplies a fallback value.

**What I learned:**
- I declared nullable strings and integers, then assigned `null` to demonstrate an absent value.
- I checked a value with `if (value != null)` before accessing its properties.
- I used `?.length` to access a string length safely.
- I used `?: 0` or another default value when a nullable value was missing.
- I applied the Elvis operator to contact details so missing email addresses or phone numbers could be displayed with a fallback.

**Examples:** `null/src/Main.kt`, `kotlin_fundamentals-9-21/src/contact.kt`, `todo/src/main/kotlin/Main.kt`.

### 10. Object-oriented programming

**Definition:** Object-oriented programming organizes code around classes and objects. A class describes properties and behaviour; an object is an instance of that class. A data class is designed to hold data. Interfaces define behaviour a class agrees to provide, while abstract classes can combine required methods with implemented methods.

**What I learned:**
- I created `car` and `smartdevice` classes with properties and methods, then created objects and accessed their members.
- I practised using a data class to represent contacts and tasks.
- I used an `enum class` to represent a fixed set of priority levels.
- I implemented an interface (`Drivable`) and an abstract parent class (`Vehicle`), then overrode their methods in `Car` and `ElectricScooter`.
- I saw how inheritance lets related classes share common properties and functions.
- I practised a bank-account class with deposit and withdrawal operations. This is an introductory exercise; its balance and withdrawal validation still need stronger encapsulation and checks.

**Examples:** `car_class/src/Main.kt`, `classandobject.kt/src/Main.kt`, `kotlin_fundamentals-9-21/src/interface-abstract.kt`, `salary/src/bank_account.kt`.

### 11. Algorithmic problem solving

**Definition:** An algorithm is a finite sequence of steps used to solve a problem. These exercises use loops, conditions, arrays and lists to calculate or transform values.

**What I learned:**
- **Find minimum and maximum:** initialise both values from the first array element, then compare each element.
- **Count even and odd numbers:** use the remainder operator `% 2` and increment counters.
- **Remove duplicates:** build a new list and add an element only when it is not already present.
- **Reverse an array:** insert each visited element at the beginning of a new list.
- **Palindrome check:** reverse the digits using `% 10` and integer division, then compare the result with the original number. I also used string reversal in a lambda example.
- **Prime check:** test whether a number has a divisor in a range.
- **Factorial:** use recursion, where a function calls itself until it reaches a base case.
- **Average:** calculate the sum of a list and divide by its size.

**Examples:** `list/src/`, `salary/src/palindrome.kt`, `salary/src/prime_no.kt`, `lambda_file/src/Main.kt`.

### 12. Random number generation

**Definition:** Random number generation produces a value selected from a specified range. A guessing game combines a random value with input, comparisons, loops and conditional messages.

**What I learned:**
- I generated a secret integer with `Random.nextInt()`.
- I repeatedly accepted guesses and compared them with the secret number.
- I used `when` to give the player a higher/lower hint and `break` when the guess matched.
- I learned to pay attention to range boundaries: Kotlin's `Random.nextInt(from, until)` excludes the upper bound.

**Example:** `random_number_generator/src/Main.kt`.

### 13. Coroutines and suspending functions

**Definition:** A coroutine is a unit of work that can suspend without blocking the thread in the same way as a regular sleep call. A `suspend` function can suspend, and `delay()` pauses a coroutine without blocking its thread. `runBlocking` bridges regular code to coroutine code by waiting for its coroutine block to finish.

**What I learned:**
- I used `runBlocking` as the entry point for a small coroutine example.
- I declared `fetchDataFromApi()` as a `suspend` function.
- I used `delay(3000)` to simulate a network delay before returning sample data.
- I understood the basic shape of an asynchronous operation, although this example simulates an API response and does not make a real network request.

**Example:** `coroutnes/src/Main.kt`.

### 14. File handling, dates and persistence

**Definition:** File handling reads and writes data outside a running process. Date APIs represent and parse calendar dates. Persistence allows application data to remain available after the program closes.

**What I learned:**
- In the enhanced console To-Do attempt, I used `File`, `readLines()` and `writeText()` to save and reload tasks.
- I used `LocalDate` and `DateTimeFormatter` to parse dates in `yyyy-MM-dd` format.
- I practised handling invalid date text with `DateTimeParseException`.
- I learned the difference between keeping tasks only in an in-memory list and saving task data to persistent storage.

**Example:** `todo/src/main/kotlin/EnhancedTodoApp.kt` (the current file still needs syntax corrections before it can compile).

### 15. Testing

**Definition:** A unit test checks a small piece of program behaviour against an expected result. Assertions compare actual values with expected values. Capturing standard output allows a test to inspect text printed by a console program.

**What I learned:**
- I used JUnit's `@Test`, `assertEquals`, `assertTrue`, and `assertFalse`.
- I tested task creation, task status, listing, removing tasks and invalid input cases.
- I used `ByteArrayOutputStream` and `PrintStream` to capture console output during a test.
- I learned that tests are stronger when they call the same production logic used by the application instead of repeating similar helper logic inside the test class.

**Example:** `todo/src/test/kotlin/TodoAppTest.kt`.

### 16. Android application structure

**Definition:** An Android application separates screen behaviour, UI components, data access and persistent storage. This archive contains a starter implementation using XML layouts, View Binding, RecyclerView, Room, LiveData, a Repository and a ViewModel.

**What I learned from the implementation:**
- **Activity and View Binding:** `MainActivity` inflates `ActivityMainBinding` and connects UI events to app logic.
- **RecyclerView and Adapter:** `TaskAdapter` displays task rows and uses a `ViewHolder` to bind task data to each row.
- **DiffUtil:** the adapter compares task IDs and contents to identify list changes.
- **Room Entity:** `Task` is marked with `@Entity` and represents a row in the `tasks` table.
- **DAO:** `TaskDao` defines SQL queries and insert, update and delete operations.
- **Database:** `TaskDatabase` creates the Room database and exposes the DAO.
- **Type converters:** `DateConverter` and `PriorityConverter` convert values Room cannot store directly into supported database types.
- **Repository:** `TaskRepository` provides a layer between the ViewModel and DAO.
- **ViewModel and LiveData:** `TaskViewModel` exposes task data and starts database operations in `viewModelScope` coroutines.
- **XML resources:** layouts define the main screen and individual task rows; menu, string, colour and theme resources configure parts of the UI.

**Example folder:** `todo/android-app/`.

The Android code is an incomplete snapshot rather than a verified, build-ready application. In addition to the missing files/resources, the adapter expects a Boolean result from its long-click callback while the current Activity callback returns `Unit`. See [Current status and items to fix](#current-status-and-items-to-fix) before treating it as a finished app.

---

## Project directory guide

All projects are stored under `IdeaProjects/` in the supplied archive.

| Project folder | What it contains | Main concepts practised |
|---|---|---|
| `car_class/` | A `car` class with two separately created car objects | Classes, properties, methods, objects, string templates |
| `classandobject.kt/` | A `smartdevice` class and one device object | Classes, properties, methods, object creation |
| `coroutnes/` | A simulated API call with a delay | Coroutines, `runBlocking`, `suspend`, `delay` |
| `demo/` | Traffic-light message selection | `when`, multiple matching values, Gradle project setup |
| `kotlin_fundamental/` | Small programs for basic syntax, flow, functions, loops, collections, maps, input and lambdas | Kotlin foundations and functional collection operations |
| `kotlin_fundamentals-9-21/` | Contact, interface/abstract-class and task-filtering examples | Nullable properties, Elvis operator, inheritance, interfaces, abstract classes, `filter`, `map`, `forEach` |
| `lambda_file/` | A combined daily-practice program | Lambda function types, filtering, string operations, palindrome logic, recursion, averages |
| `list/` | Array and list exercises | Min/max, even/odd counts, duplicate removal, reversing, pairs |
| `null/` | Nullable actor-name examples | Nullable types, null checks, safe calls, Elvis operator |
| `random_number_generator/` | Console number-guessing game | Random values, input, loops, `when`, `break`, `continue` |
| `salary/` | Salary calculation, bank-account example, palindrome and prime checks | Conditions, classes, arithmetic, loops, algorithms |
| `string_interpolation/` | String templates, numeric ranges and nested-loop experiments | String interpolation, ranges, nested loops |
| `todo/` | Basic and enhanced CLI To-Do code, tests, guide, and an Android app source folder | Data classes, mutable collections, input validation, file handling, JUnit, Room, MVVM-style separation |
| `Todo_list/` | Menu-driven console To-Do application | Data classes, mutable lists, menu loops, CRUD operations, validation |
| `welcom_back/` | Small function, `when`, and string-template exercises | Functions, conditionals, string interpolation |

### Key files in the To-Do projects

| File | Purpose |
|---|---|
| `todo/src/main/kotlin/Main.kt` | Basic command-line To-Do menu with add, list, complete and remove operations |
| `todo/src/main/kotlin/EnhancedTodoApp.kt` | Extended task model with category, due date, priority, description, filters, search, statistics and file read/write attempts |
| `todo/src/test/kotlin/TodoAppTest.kt` | JUnit tests for task behaviour and console output |
| `Todo_list/src/Main.kt` | Another standalone menu-driven To-Do implementation |
| `todo/android-app/app/src/main/java/com/example/todoapp/` | Android Activity, Adapter, Room data layer, Repository and ViewModel |

---

## Current status and items to fix

This is a learning archive, so some files are experiments or unfinished exercises. I am keeping these notes visible so the repository does not claim more than the code currently demonstrates.

1. **Enhanced console To-Do:** `todo/src/main/kotlin/EnhancedTodoApp.kt` contains incomplete expressions, including `appendLine("="50)`, `appendLine("="  30)`, and `(completed 100.0 / total)`. These need correction before this file can compile. The file is named `tasks.json`, but the current save function writes pipe-separated text rather than JSON.
2. **Android To-Do snapshot:** `MainActivity.kt` references `AddTaskDialogFragment` and `TaskDetailsDialogFragment`, which are not present in the supplied archive. The menu XML also references drawable icons that are not included, and the manifest references XML/launcher resources not present in the archived source list. Search currently displays a message rather than filtering the list, and the overdue filter is marked as not implemented. The adapter also declares its long-click callback as `(Task) -> Boolean`, but `MainActivity` passes a callback that calls `showDeleteDialog()` and returns `Unit`; those types need to be made consistent. The Android folder should therefore be treated as an architecture experiment, not a verified finished app.
3. **Number guessing range:** `Random.nextInt(1, 100)` generates values from 1 through 99 because the upper bound is exclusive, although the prompt says 1 to 100. The input conversion also uses `toInt()`, which can throw for non-numeric text.
4. **Prime-number exercise:** `salary/src/prime_no.kt` prints a non-prime message for values below 2 but does not stop execution, so those values can later be reported as prime. Its `2 until prime / 2` range also misses the divisor 2 when the input is 4.
5. **Bank-account exercise:** `salary/src/bank_account.kt` checks that a withdrawal amount is positive but does not check whether the account has enough balance. It can therefore produce a negative balance.
6. **Traffic-light example:** `demo/src/main/kotlin/Main.kt` assigns `"Amber  "` with trailing spaces, so it does not match the `"Amber"` branch as written.
7. **Nested-loop experiments:** `string_interpolation/cob.kt` and `conditions.kt` use `i` in the range `i..5` before `i` has been defined. These files need an initial range value, such as `1..5`.
8. **Array/list label:** `kotlin_fundamental/src/collections.kt` labels `shapes[1]` as the last item, but index `1` is the second item in the three-element list.
9. **Empty exercise file:** `list/src/assending_order.kt` is empty and does not yet contain an ascending-order implementation.
10. **Testing improvement:** `TodoAppTest.kt` contains test-local helper implementations for some task operations. A future improvement is to move the task logic into reusable functions/classes and have tests call that same production logic directly.

---

## Running the examples

The folders are separate exercises and may each contain a `main()` function. Run one example at a time rather than trying to launch the entire archive as one application.

### Option 1: IntelliJ IDEA

1. Open the specific project folder you want to practise.
2. Open the `.kt` file containing the example's `main()` function.
3. Select the run icon beside `main()` or create a run configuration for that file.
4. Check that the project uses a compatible JDK and Kotlin setup.

### Option 2: Kotlin command line

For a standalone Kotlin file, with the Kotlin compiler and a JDK installed:

```bash
kotlinc path/to/Main.kt -include-runtime -d app.jar
java -jar app.jar
```

Replace `path/to/Main.kt` with the file you want to run. Some projects use external dependencies (for example, the coroutine example) and need their Gradle configuration and dependencies rather than the standalone command above.

### To-Do project note

The basic console To-Do code is in `todo/src/main/kotlin/Main.kt` and the separate menu implementation is in `Todo_list/src/Main.kt`. The enhanced console source and Android source currently need the fixes listed above before they should be treated as runnable projects. The archived `todo` folder does not include a Gradle wrapper, even though its `run.bat` script expects `gradlew.bat` to exist.

---

## Tools and technologies represented

- **Language:** Kotlin
- **IDE/project environment:** IntelliJ IDEA / Android Studio project files
- **Build system:** Gradle in selected projects
- **Testing:** JUnit and Kotlin test dependencies in the console To-Do project configuration
- **Android UI:** Activities, XML layouts, View Binding, RecyclerView, Material Components
- **Local database:** Room
- **Lifecycle/data observation:** ViewModel and LiveData
- **Asynchronous work:** Kotlin Coroutines

---

## What I want to practise next

- Correct the unfinished examples and add test cases for edge conditions.
- Improve input validation and avoid unsafe conversions where user input is involved.
- Strengthen OOP design by making state private and validating changes through methods.
- Refactor repeated code into reusable functions and classes.
- Test the same business logic that the application actually runs.
- Complete the Android To-Do screens and resources, then verify the Room/ViewModel/RecyclerView flow on an emulator or device.
- Add clear examples of sorting, searching, exception handling and more coroutine-based work.

---

## Learning principle

I am using this repository as a practical learning journal: write a small example, understand the language feature behind it, test the behaviour, identify edge cases, and improve the implementation. The goal is not only to collect code snippets, but to understand why each part works and how the concepts combine inside a real application.
