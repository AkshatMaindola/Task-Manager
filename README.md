# Task Manager

A React task tracker with a Spring Boot REST API and MySQL. It supports creating, listing, editing, completing, and deleting tasks. Tasks can have due dates, and the backend records when they’re created, updated, or completed.

## Run the backend

Prerequisites: JDK 21 and a running MySQL server. Create a local `task` schema and use an account with access to it.

```sql
CREATE DATABASE IF NOT EXISTS task;
```

From the repository root, run this in PowerShell, replacing the placeholders with your local MySQL credentials:

```powershell
cd taskManagerBackend
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://127.0.0.1:3306/task'
$env:SPRING_DATASOURCE_USERNAME = '<mysql-user>'
$env:SPRING_DATASOURCE_PASSWORD = '<mysql-password>'
$env:SERVER_ADDRESS = '127.0.0.1'
.\mvnw.cmd spring-boot:run
```

On macOS or Linux, export the same environment variables and run `./mvnw spring-boot:run`. The default schema setting is `update`, so the tables are not dropped at shutdown. Use a dedicated development database.

In a second terminal, list the tasks:

```powershell
curl.exe -i http://127.0.0.1:8080/
```

A fresh database returns `200 OK` with `[]`.
