# Task Manager

A React task tracker with a Spring Boot REST API and PostgreSQL. It supports creating, listing, editing, completing, and deleting tasks. Tasks can have due dates, and the backend records when they’re created, updated, or completed.

## Run the app

Prerequisites: Node.js, JDK 21, and a running PostgreSQL server with a `taskManager` database. The backend defaults to `localhost:5432`, username `postgres`, and password `root`; override these with the `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` environment variables if needed.

From the repository root, install the dependencies once:

```powershell
npm install
npm install --prefix frontend
```

Then start both the Spring Boot backend and Vite frontend with one command:

```powershell
npm run dev
```

The frontend is available at `http://localhost:5173` and the backend at `http://localhost:8080`. Press `Ctrl+C` to stop both.
