# Hospital Management System

## Project Overview
The Hospital Management System is a Java-based console application developed to manage hospital operations such as patient records, doctor details, and appointment bookings.

## Technologies Used
- Java
- MySQL
- JDBC
- Eclipse IDE

## Features
- Add, view, update, and delete patient records.
- Manage doctor information.
- Book and manage patient appointments.
- Store and retrieve data using a MySQL database.
- Database connectivity using JDBC.

## Project Structure

```text
HospitalManagementSystem/
├── src/
│   └── com/hospital/
│       ├── dao/
│       ├── main/
│       ├── model/
│       └── util/
├── lib/
│   └── mysql-connector-j-26.7.0.jar
├── .gitignore
├── .classpath
└── .project
```

## Database Configuration

1. Install MySQL and create a database named `hospital_management`.
2. Create the required tables.
3. Configure the database credentials using environment variables:
   - `DB_USER`
   - `DB_PASSWORD`
4. Ensure the MySQL Connector JAR is available in the `lib` folder.

**Note:** Never store actual database passwords in the source code or upload them to GitHub.

## How to Run
1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Configure the MySQL database.
4. Set the database environment variables.
5. Run `Main.java`.

## Author
Developed as a Java and MySQL project to practice object-oriented programming, JDBC, and database management.
