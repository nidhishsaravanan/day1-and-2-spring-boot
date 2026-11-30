import express from "express";
import cors from "cors";
import fs from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { randomUUID } from "node:crypto";

const app = express();
const PORT = process.env.PORT || 5000;
const here = path.dirname(fileURLToPath(import.meta.url));
const dataFolder = path.join(here, "data");
const dataFile = path.join(dataFolder, "tasks.json");

app.use(cors());
app.use(express.json());

async function readTasks() {
  await fs.mkdir(dataFolder, { recursive: true });
  try {
    return JSON.parse(await fs.readFile(dataFile, "utf8"));
  } catch (error) {
    if (error.code !== "ENOENT") throw error;
    await fs.writeFile(dataFile, "[]", "utf8");
    return [];
  }
}

async function saveTasks(tasks) {
  await fs.mkdir(dataFolder, { recursive: true });
  await fs.writeFile(dataFile, JSON.stringify(tasks, null, 2), "utf8");
}

function cleanTask(input) {
  const title = String(input.title || "").trim();
  if (!title) return null;
  const priority = ["Low", "Medium", "High"].includes(input.priority)
    ? input.priority : "Medium";
  return {
    title,
    description: String(input.description || "").trim(),
    priority,
    dueDate: input.dueDate || "",
    completed: Boolean(input.completed)
  };
}

app.get("/api/health", (_req, res) => {
  res.json({ status: "ok", service: "TaskFlow API" });
});

app.get("/api/tasks", async (_req, res, next) => {
  try {
    const tasks = await readTasks();
    res.json(tasks.sort((a, b) => new Date(b.createdAt) - new Date(a.createdAt)));
  } catch (error) { next(error); }
});

app.post("/api/tasks", async (req, res, next) => {
  try {
    const fields = cleanTask(req.body);
    if (!fields) return res.status(400).json({ message: "A task title is required." });
    const tasks = await readTasks();
    const task = { id: randomUUID(), ...fields, createdAt: new Date().toISOString() };
    tasks.unshift(task);
    await saveTasks(tasks);
    res.status(201).json(task);
  } catch (error) { next(error); }
});

app.put("/api/tasks/:id", async (req, res, next) => {
  try {
    const fields = cleanTask(req.body);
    if (!fields) return res.status(400).json({ message: "A task title is required." });
    const tasks = await readTasks();
    const index = tasks.findIndex(task => task.id === req.params.id);
    if (index < 0) return res.status(404).json({ message: "Task not found." });
    tasks[index] = { ...tasks[index], ...fields, updatedAt: new Date().toISOString() };
    await saveTasks(tasks);
    res.json(tasks[index]);
  } catch (error) { next(error); }
});

app.patch("/api/tasks/:id/toggle", async (req, res, next) => {
  try {
    const tasks = await readTasks();
    const task = tasks.find(item => item.id === req.params.id);
    if (!task) return res.status(404).json({ message: "Task not found." });
    task.completed = !task.completed;
    task.updatedAt = new Date().toISOString();
    await saveTasks(tasks);
    res.json(task);
  } catch (error) { next(error); }
});

app.delete("/api/tasks/:id", async (req, res, next) => {
  try {
    const tasks = await readTasks();
    const remaining = tasks.filter(task => task.id !== req.params.id);
    if (remaining.length === tasks.length) return res.status(404).json({ message: "Task not found." });
    await saveTasks(remaining);
    res.status(204).end();
  } catch (error) { next(error); }
});

app.delete("/api/tasks", async (_req, res, next) => {
  try {
    await saveTasks([]);
    res.status(204).end();
  } catch (error) { next(error); }
});

app.use((error, _req, res, _next) => {
  console.error(error);
  res.status(500).json({ message: "Something went wrong on the server." });
});

app.listen(PORT, () => console.log(`TaskFlow API running at http://localhost:${PORT}`));
