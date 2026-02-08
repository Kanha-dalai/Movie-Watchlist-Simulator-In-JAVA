# 🎬 Movie Watchlist Simulator (Java + JDBC)

A **console-based Java application** that allows users to manage a movie watchlist using **MySQL** and **JDBC**.  
Users can add, view, update, and delete movies from the database through a simple menu-driven interface.

---

## 📌 Features

- ➕ Add a new movie  
- 📄 View all movies  
- ✏️ Update movie rating & status  
- ❌ Delete a movie  
- 🔁 Menu-driven loop until exit  

---

## 🛠️ Technologies Used

- Java (Core + JDBC)
- MySQL Database
- VS Code
- Git & GitHub

---

## 🗄️ Database Structure

**Database Name:** `movie`  
**Table Name:** `watchlist`

```sql
CREATE TABLE watchlist (
    sl INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    genre VARCHAR(50),
    rating DOUBLE,
    status VARCHAR(20)
);
