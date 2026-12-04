# Student Registration - HTML + Java + Maven

A small beginner-friendly web project. The HTML form collects a student's name,
email, and course. A Java Servlet receives the form and displays the submitted
details. Maven builds the project as a WAR file.

## Requirements
- JDK 11 or later
- Apache Maven
- Apache Tomcat 9 (Tomcat 9 uses `javax.servlet`, as this project does)

## Build
Open a terminal in this project folder and run:

```bash
mvn clean package
```

The WAR file will be created at:

```text
target/student-registration.war
```

## Run on Tomcat 9
1. Start Tomcat.
2. Copy `target/student-registration.war` into Tomcat's `webapps` folder.
3. Open:

```text
http://localhost:8080/student-registration/
```

If Tomcat uses another host or port, change the URL accordingly.

## Project structure

```text
student-registration/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/example/StudentServlet.java
        └── webapp/
            ├── index.html
            └── style.css
```

Note: This demo displays submitted details but does not save them to a database.
