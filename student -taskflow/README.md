# TaskFlow — Personal Task Planner

A full-stack task management app built with React, Vite, Node.js and Express. It is an independently structured implementation inspired by the feature scope of the shared reference project.

## Features
- Create, edit, complete and delete tasks
- Priority levels and due dates
- Search tasks by title or description
- Filter by status and priority
- Dashboard counts and completion progress
- JSON-file persistence on the server
- Responsive layout and light/dark theme

## Requirements
Node.js 18+ and npm.

## Run locally
Open a terminal in this folder:

```bash
npm run install:all
npm run dev
```

Frontend: http://localhost:5173  
API: http://localhost:5000/api/tasks

The server creates `server/data/tasks.json` automatically when first started.

## Project structure
```text
taskflow-student/
├── client/
│   ├── index.html
│   ├── package.json
│   └── src/
│       ├── App.jsx
│       ├── main.jsx
│       └── style.css
└── server/
    ├── package.json
    ├── index.js
    └── data/
```

## Before submission
Run the app, test the main actions, and make sure you can explain the API routes and React state flow. Add your own screenshots and describe any further changes you personally make. If you used the shared repository as a reference, acknowledge that appropriately where your course requires it.
