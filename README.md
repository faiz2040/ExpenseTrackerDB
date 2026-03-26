Expense Tracker (Database Version)
A robust Java console application that tracks personal expenses with persistent storage using MySQL and JDBC.

📖 The Story
This project represents a significant milestone in my development journey. I migrated from using in-memory data structures to a persistent database solution. This ensures that expense data is saved permanently to disk and survives program restarts.

🛠 Tech Stack
Language: Java
Database: MySQL (Workbench)
Connectivity: JDBC (Java Database Connectivity)

✨ Features
Add Expense: Insert new records with a description and amount.
Data Persistence: All data is stored in a MySQL database.
Analytics:
Calculate Total Expense (Using SQL SUM).
Find Highest Expense (Using SQL MAX).
History: View all records, sorted by newest first (Descending Order).

🚀 How to Run
Setup MySQL:
Open MySQL Workbench.
Run the following SQL to create the database and table:
CREATE DATABASE expense_tracker_db;USE expense_tracker_db;CREATE TABLE expenses (    id INT AUTO_INCREMENT PRIMARY KEY,    description VARCHAR(100),    amount DECIMAL(10, 2),    purchase_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP);
Setup Java:
Clone or download this project.
Add the MySQL Connector JAR to your Project Libraries in IntelliJ.
Open ExpenseTrackerApp.java.
Configuration:
Locate the String password variable in the code.
Replace "YOUR_MYSQL_PASSWORD" with your actual MySQL root password.
Execute:
Run the main method in IntelliJ.

💡 Key Learnings
Through building this project, I mastered:

Database Design: Creating schemas, tables, and understanding Primary Keys & Auto Increment.
JDBC Architecture: Using DriverManager, Connection, and PreparedStatement.
SQL Queries: Writing INSERT, SELECT, SUM, and MAX queries.
Result Processing: Iterating through ResultSet to display data.
Exception Handling: Managing SQLExceptions using Try-Catch blocks.