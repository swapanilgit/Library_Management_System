# 📘 Library Management System - Documentation

---

## 📌 1. Project Overview

The **Library Management System** is a console-based Java application developed using Object-Oriented Programming (OOP) principles.
It helps manage books and members in a library efficiently.

### 🎯 Objectives:

* Manage book records
* Register library members
* Handle book borrowing and returning
* Provide search functionality
* Implement OOP concepts in a real-world scenario

---

## 🧱 2. System Architecture

The system is divided into four main classes:

### 🔹 1. Book Class

Represents a book in the library.

#### Attributes:

* ISBN (String)
* Title (String)
* Author (String)
* Genre (String)
* Availability (boolean)

#### Methods:

* Getters and Setters
* `displayInfo()` – displays book details

---

### 🔹 2. Member Class

Represents a library member.

#### Attributes:

* Member ID (String)
* Name (String)
* Contact (String)
* Borrowed Books (ArrayList)

#### Methods:

* `borrowBook(Book book)` – borrows a book
* `returnBook(Book book)` – returns a book
* Getters and Setters

---

### 🔹 3. Library Class

Acts as the main manager for books and members.

#### Attributes:

* List of Books (ArrayList)
* List of Members (ArrayList)

#### Methods:

* `addBook()` – adds a new book
* `addMember()` – registers a member
* `findBookByIsbn()` – searches book by ISBN
* `findMemberById()` – searches member
* `searchBooks()` – searches by keyword
* `displayAllBooks()`
* `displayAvailableBooks()`

---

### 🔹 4. LibrarySystem Class

Main class containing the program execution logic.

#### Responsibilities:

* Menu-driven interface
* User input handling
* Calling library methods

---

## 🔐 3. OOP Concepts Used

### ✔ Encapsulation

* All class variables are private
* Access controlled using getters and setters

### ✔ Abstraction

* Complex logic is hidden inside methods like `borrowBook()` and `searchBooks()`

### ✔ Classes and Objects

* Real-world entities modeled as classes
* Multiple objects created (Books, Members)

### ✔ Data Hiding

* Direct access to fields is restricted

---

## 🔄 4. System Workflow

1. User starts the application
2. Menu is displayed
3. User selects an option
4. Corresponding operation is executed
5. Output is shown on console

---

## 🔍 5. Search Functionality

* Uses **linear search algorithm**
* Searches by:

  * Title
  * Author
  * Genre
* Case-insensitive comparison is applied

---

## ⚙️ 6. Functional Features

* ✔ Add new books
* ✔ Register members
* ✔ Display all books
* ✔ Display available books
* ✔ Borrow books
* ✔ Return books
* ✔ Search books

---

## 🧪 7. Testing & Validation

### ✅ Test Cases:

| Test Case               | Expected Result            |
| ----------------------- | -------------------------- |
| Add Book                | Book added successfully    |
| Borrow Available Book   | Success                    |
| Borrow Unavailable Book | Error message              |
| Return Book             | Success                    |
| Search Book             | Matching results displayed |

---

## 📂 8. Project Structure

```
LibraryManagementSystem/
│── README.md
│── docs/
│   └── documentation.md
│
│── src/
│   ├── Book.java
│   ├── Member.java
│   ├── Library.java
│   └── LibrarySystem.java
```

---

## 🚀 9. Setup Instructions

1. Install Java (JDK 8 or above)
2. Open terminal / command prompt
3. Navigate to project folder

### Compile:

```
javac src/*.java
```

### Run:

```
java src/LibrarySystem
```

---

## 📊 10. Sample Output

```
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add New Book
2. Register New Member
3. Display All Books
4. Display Available Books
5. Search Books
6. Borrow Book
7. Return Book
8. Exit
```

---

## 🚀 11. Future Enhancements

* Add due date system
* Fine calculation for late returns
* Database integration (MySQL / MongoDB)
* GUI using JavaFX or Swing

---

## 📌 12. Conclusion

This project demonstrates the practical implementation of Object-Oriented Programming concepts in Java.
It models real-world library operations and provides a strong foundation for building larger applications.

---

## 👨‍💻 Author

**Swapanil Gupta**

---
