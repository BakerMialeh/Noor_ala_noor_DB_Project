# Noor Ala Noor | نُّورٌ عَلَىٰ نُورٍ

A desktop management system for a Quran memorization and recitation center. It keeps students, teachers, courses, recitations, and grades in one place, with a separate dashboard for each type of user.

Built with **JavaFX** and **PostgreSQL** as a Database course project (2024/2025).

📄 **[Read the full project report](https://drive.google.com/drive/folders/1Y89P5Ppl0C6JxwOXeb699phTHIJkjVjn?usp=sharing)**: ER diagram, database mapping, normalization, and screenshots of every screen.

## Contents

- [Features](#features)
- [Tech stack](#tech-stack)
- [Database design](#database-design)
- [Getting started](#getting-started)
- [Future improvements](#future-improvements)
- [Report and references](#report-and-references)

## Features

### All users

- Sign up and log in, with the dashboard chosen by role
- Recover a forgotten password with a verification code sent by email
- Change password

### Administrator

- Home page with animated counters, a pie chart, and a bar chart of course capacities
- Add courses and regiments
- View, search, and delete teachers, students, and courses
- Assign teachers and students to courses
- Print teacher and student reports with JasperReports

### Teacher

- Home page with course, student, and regiment statistics
- View and search their own students, and edit grades and attendance directly in the table
- Add recitations to a course (part, surah, first and last verse)
- Print recitation reports and student certificates
- Edit profile

### Student

- Home page with recitations, grades, attendance, and a countdown to the next class
- Read the Holy Quran inside the app, with page-flip sounds
- Browse the available courses and join one
- Edit profile

## Tech stack

| Purpose | Technology |
| --- | --- |
| Language | Java |
| User interface | JavaFX 21, FXML, CSS, Scene Builder |
| Database | PostgreSQL, accessed through JDBC (driver 42.7.5) |
| Reports | JasperReports 6.21.3, designed in Jaspersoft Studio |
| Quran PDF viewer | Apache PDFBox 2.0.34 |
| Email | Jakarta Mail 2.0.1 |
| Build tool | Maven |

## Database design

The report analyzes each table for normalization up to BCNF.

| Table | Stores | Primary key |
| --- | --- | --- |
| `users` | Account and contact details, role | `userid` |
| `student` | A student's course and regiment | `studentid` |
| `teacher` | Qualification, course, and regiment | `teacherid` |
| `teacher_phone` | Teacher phone numbers | `teacherid`, `phonenumber` |
| `course` | Capacity, location, schedule, and type | `courseid` |
| `regiment` | Number of lessons | `regimentid` |
| `recitation` | Type, part, surah, and verse range | `recitationid` |
| `grades` | Grade, date, and attendance per recitation | `studentid`, `recitationid` |
| `rec_teacher` | Teachers linked to recitations | `teacherid`, `recitationid` |
| `schedulable` | Teachers linked to courses | `teacherid`, `courseid` |


## Getting started

### Requirements

- JDK 17 or later
- PostgreSQL
- IntelliJ IDEA, or another IDE with Maven support

### Setup

1. Clone this repository.
2. Open the `Noor_ala_noor_DB_Project` folder in your IDE and let Maven download the dependencies.
3. Create a PostgreSQL database with the tables described above.
4. Set your own database URL, username, and password in the project's connection code.
5. For password recovery, set the email account that sends the verification codes.
6. Add the Quran PDF as `src/main/resources/quraan.pdf`. It is not included because it is larger than GitHub's 100 MB file limit.
7. Run the application's main class.

> Accounts with user ID `1` or `2` are administrators. Add at least one regiment before you add a course.

## Future improvements

- Multiple languages
- Finer role-based permissions
- Detailed student progress dashboards
- Mobile or web version
- More exportable reports