# Signup Form Using Servlet (`java-webapp-04`)

A Java web application demonstrating a **Signup Form using Jakarta Servlet** (`jakarta.servlet-api` 6.0.0) packaged as a WAR with Apache Maven.

## Features

- **HTML Signup Form (`Signup.html`)**: Collects user details including:
  - First Name & Last Name
  - Date of Birth
  - Email & Password
  - Country (`India`, `Saudi Arabia`, `Australia`)
  - Gender (`Male`, `Female`)
  - Update Preferences (`Email`, `SMS`, `WhatsApp` — multi-select checkboxes)
- **Servlet Handling (`SignupPageServlet`)**:
  - Mapped to `/signup` via `WEB-INF/web.xml`
  - Reads form parameters using `HttpServletRequest.getParameter()` and `getParameterValues()`
  - Renders an HTML confirmation page displaying the submitted registration details

## Tech Stack

- **Language:** Java (21)
- **Web API:** Jakarta Servlet API `6.0.0`
- **Build Tool:** Apache Maven (`war` packaging)
- **Configuration:** `WEB-INF/web.xml` (Jakarta EE 6.0)

## Project Structure

```text
java-webapp-04/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/codegnan/app/javawebapp04/servlet/
        │       └── SignupPageServlet.java
        └── webapp/
            ├── Signup.html
            └── WEB-INF/
                └── web.xml
```

## Build & Run

1. **Build the WAR file:**
   ```bash
   mvn clean package
   ```
   This generates `target/javawebapp04.war`.

2. **Deploy to a Servlet Container:**
   - Deploy `target/javawebapp04.war` to Apache Tomcat 10.1+ (or any Jakarta EE 10 / Servlet 6.0 compatible server).
   - Open `http://localhost:8080/javawebapp04/` in your browser (`Signup.html` is configured as the welcome file).
