# Student CRUD Operation (Spring MVC)

A simple Student management web application that demonstrates Create, Read, Update, and Delete (CRUD) operations. Built for learning and practice using Spring (MVC) and deployed on a servlet container like Tomcat. This repository is prepared to be uploaded to GitHub with a clear README.

## Overview
- Manages basic student records and provides CRUD functionality.
- Structured as a Java web application with `src/main/java` and `src/main/webapp`.
- Intended for use with Eclipse/Spring Tools Suite (STS).
 
## Project Link
- GitHub Profile: https://github.com/VishwaKumar07

## Features
- Add new students.
- List all students.
- Edit existing student details.
- Delete students.
- Basic validation and feedback messages (implementation-dependent).

## Tech Stack
- Java 8+ (or compatible)
- Spring Framework (MVC)
- JSP/Servlets (views under `src/main/webapp`)
- JDBC/JPA/Hibernate for data access (adjust to your implementation)
- Apache Tomcat 9+ (or any compatible servlet container)

## Project Structure
```
StudentCurdOperation/
├── src/
│   └── main/
│       ├── java/            # Controllers, services, repositories, entities
│       └── webapp/          # JSPs, static assets, WEB-INF
├── build/classes/            # Compiled classes (Eclipse/STS)
└── .settings, .classpath, .project
```

## Prerequisites
- JDK `8+`
- Eclipse or Spring Tools Suite (STS)
- Apache Tomcat `9+`
- A relational database (e.g., MySQL). You can adapt to H2/PostgreSQL.

## Setup
1. Clone the repository
   - `git clone https://github.com/<your-username>/StudentCurdOperation.git`
   - `cd StudentCurdOperation`
2. Import into Eclipse/STS
   - File → Import → Existing Projects into Workspace → Select this folder.
3. Configure server
   - Add Apache Tomcat (Window → Preferences → Server → Runtime Environments).
   - Right-click project → Run As → Run on Server → Select Tomcat.
4. Configure database connection
   - Update your datasource properties in the Spring configuration (e.g., context XML or properties file) to match your DB.
   - Typical properties: driver class, JDBC URL, username, password.
5. Ensure table/schema exists (see example below).

## Example Database Schema (MySQL)
```sql
CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) UNIQUE,
  phone VARCHAR(20),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Running Locally
- Start Tomcat from within Eclipse/STS.
- Deploy the `StudentCurdOperation` project.
- Access the app at `http://localhost:8080/StudentCurdOperation/` (the exact context path may vary by server config).

## Endpoints (Typical)
- `GET /students` — list students
- `GET /students/new` — show create form
- `POST /students` — create a student
- `GET /students/{id}/edit` — show edit form
- `POST or PUT /students/{id}` — update a student
- `POST or DELETE /students/{id}/delete` — delete a student

Note: Actual endpoints may differ based on your controllers; update this section to match your routes.

## Troubleshooting
- 404 on JSPs: Ensure views are under `src/main/webapp/WEB-INF/jsp` (or your configured view resolver path).
- DB connection errors: Verify JDBC URL, driver, credentials, and the DB server is running.
- Classpath issues: Clean the project (Project → Clean) and re-deploy.

## Contributing
- Fork the repo, create a feature branch, make changes, and open a pull request.
- For larger changes, open an issue first to discuss.

## License
- Add a license of your choice (e.g., MIT) if you plan to open-source.

## Screenshots
The UI shows a school-themed dashboard with CRUD actions.

![Dashboard](docs/screenshots/dashboard.png)

- ![Add](docs/screenshots/add.png)
- ![View](docs/screenshots/view.png)
- ![Update](docs/screenshots/update.png)
- ![Delete](docs/screenshots/delete.png)

To display correctly on GitHub, create `docs/screenshots/` and save images with the names above.

## Acknowledgements
- Built with Spring Framework and tested on Apache Tomcat.
- Developed in Eclipse/Spring Tools Suite (STS).