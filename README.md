# University Management System

A simple Java console app that stores students, courses and enrollments in PostgreSQL using JDBC.

## What you need
- Java 17 or newer
- Maven
- PostgreSQL

## How to run
1. Create the database:
   ```
   psql -U postgres -c "CREATE DATABASE university;"
   ```
2. Open `src/main/java/com/university/dao/DBConnection.java` and set your PostgreSQL username and password.
3. Start the app:
   ```
   mvn compile exec:java
   ```
The tables are created automatically the first time you run it.

## Project structure
```
model/   Person, Student, UndergraduateStudent, GraduateStudent, Instructor, Course   (Lab 1)
dao/     DBConnection, StudentDAO, CourseDAO, EnrollmentDAO                           (Lab 2)
Main     The console menu                                                              (Lab 3)
```

## Where each lab topic is
| Topic | Where to look |
|---|---|
| Inheritance | `Student` and `Instructor` extend `Person` |
| Encapsulation | private fields with getters/setters in every model class |
| Polymorphism | `calculateGPA()` is different in `UndergraduateStudent` and `GraduateStudent` |
| Collections | `List` (grades, instructor's courses), `Set` (course students), `Map` (students with courses in `StudentDAO`) |
| CRUD | the DAO classes |
| PreparedStatement | every SQL query uses `?` placeholders |
| JOIN | `StudentDAO.getStudentsWithCourses()` |
| Exception handling | `Main` catches bad input and database errors and prints a clear message |

## GPA rules
- **Undergraduate:** average score / 25 (so 100 = 4.0)
- **Graduate:** same, but a score below 70 counts as 0

## Database tables
- `students` (id, name, email, type)
- `courses` (id, code, title, credits, instructor_name)
- `enrollments` (id, student_id, course_id, grade)

## Git / GitHub (Lab 3.3)
Use one branch per feature, then open a Pull Request:
```
git checkout -b feature/add-student
git add .
git commit -m "Add student feature"
git push -u origin feature/add-student
```
Requestgit  a teammate to review the Pull Request, then merge it into `main`. If two people change the same line, Git shows a conflict: open the file, keep the correct lines, delete the `<<<<<<<`, `=======`, `>>>>>>>` markers, then `git add` and `git commit`.
