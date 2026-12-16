# Assignment 1 - Student Management System
## Project Overview
I created a student management system using Java.
The main goal is to manage student information, GPA and Credits. I used OOP ,arrays ,loops and conditions.
## Class Descriptions 
### Student Class
I used five private fields: name, id , major , GPA and credits
I created a constructor,getters and setters.
I used addCredits(),updateGPA(),isHonors() and toString() methods. I also added input validation.
### Course Class
I used courseName ,instructor and an array of students.The constructor initializes the course information. I created methods to add students, calculate average GPA and find the student with the most credits. I used composition to connect Student and Course classes.
### Main Class
I created 10 students and used three static methods:
- getTopStudent()
- countHonors()
- totalCredits()
## How to Compile and Run
```bash
cd src
javac *.java
java Main 
```
## Screenshot
![Program Output](docs/screenshots/img.png)
## Reflection 
I learned how to use OOP and connect different classes. Working with methods and arrays was a little difficult.
Encapsulation helped me protect student data. OOP made my code more organized and easier to understand.