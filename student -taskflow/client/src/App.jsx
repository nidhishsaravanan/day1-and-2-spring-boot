import { useEffect, useMemo, useState } from "react";

const API = "http://localhost:5000/api";
const blankTask = { title: "", description: "", priority: "Medium", dueDate: "" };

async function request(path, options = {}) {
  const response = await fetch(`${API}${path}`, {
    headers: { "Content-Type": "application/json" },
    ...options
  });
  if (!response.ok) {
    const problem = await response.json().catch(() => ({}));
    throw new Error(problem.message || "Request failed");
  }
  return response.status === 204 ? null : response.json();
}

function prettyDate(value) {
  if (!value) return "No due date";
  return new Date(`${value}T00:00:00`).toLocaleDateString(undefined, {
    day: "numeric", month: "short", year: "numeric"
  });
}

export default function App() {
  const [tasks, setTasks] = useState([]);
  const [form, setForm] = useState(blankTask);
  const [editingId, setEditingId] = useState(null);
  const [search, setSearch] = useState("");
  const [status, setStatus] = useState("All");
  const [priority, setPriority] = useState("Any priority");
  const [dark, setDark] = useState(false);
  const [busy, setBusy] = useState(true);
  const [error, setError] = useState("");

  async function loadTasks() {
    try {
      setError("");
      setTasks(await request("/tasks"));
    } catch (err) {
      setError(`${err.message}. Is the API server running?`);
    } finally { setBusy(false); }
  }

  useEffect(() => { loadTasks(); }, []);

  const completed = tasks.filter(task => task.completed).length;
  const pending = tasks.length - completed;
  const progress = tasks.length ? Math.round((completed / tasks.length) * 100) : 0;

  const visibleTasks = useMemo(() => {
    const term = search.toLowerCase().trim();
    return tasks.filter(task => {
      const matchesText = !term || `${task.title} ${task.description}`.toLowerCase().includes(term);
      const matchesStatus = status === "All" ||
        (status === "Open" && !task.completed) ||
        (status === "Done" && task.completed);
      const matchesPriority = priority === "Any priority" || task.priority === priority;
      return matchesText && matchesStatus && matchesPriority;
    });
  }, [tasks, search, status, priority]);

  function changeField(event) {
    setForm(current => ({ ...current, [event.target.name]: event.target.value }));
  }

  async function submitTask(event) {
    event.preventDefault();
    if (!form.title.trim()) return;
    try {
      const saved = await request(editingId ? `/tasks/${editingId}` : "/tasks", {
        method: editingId ? "PUT" : "POST",
        body: JSON.stringify(form)
      });
      setTasks(current => editingId
        ? current.map(task => task.id === editingId ? saved : task)
        : [saved, ...current]);
      setForm(blankTask);
      setEditingId(null);
      setError("");
    } catch (err) { setError(err.message); }
  }

  function beginEdit(task) {
    setEditingId(task.id);
    setForm({
      title: task.title,
      description: task.description,
      priority: task.priority,
      dueDate: task.dueDate || ""
    });
    window.scrollTo({ top: 0, behavior: "smooth" });
  }

  async function toggleTask(id) {
    try {
      const updated = await request(`/tasks/${id}/toggle`, { method: "PATCH" });
      setTasks(current => current.map(task => task.id === id ? updated : task));
    } catch (err) { setError(err.message); }
  }

  async function removeTask(id) {
    if (!window.confirm("Delete this task?")) return;
    try {
      await request(`/tasks/${id}`, { method: "DELETE" });
      setTasks(current => current.filter(task => task.id !== id));
    } catch (err) { setError(err.message); }
  }

  async function clearCompleted() {
    const finished = tasks.filter(task => task.completed);
    if (!finished.length || !window.confirm(`Delete ${finished.length} completed task(s)?`)) return;
    try {
      await Promise.all(finished.map(task => request(`/tasks/${task.id}`, { method: "DELETE" })));
      setTasks(current => current.filter(task => !task.completed));
    } catch (err) { setError(err.message); }
  }

  return (
    <main className={dark ? "app dark" : "app"}>
      <div className="shell">
        <header className="topbar">
          <a className="brand" href="#"><span className="brand-mark">✓</span><span>taskflow<span className="brand-dot">.</span></span></a>
          <div className="top-actions">
            <span className="today-label">{new Date().toLocaleDateString(undefined, { weekday: "short", day: "numeric", month: "short" })}</span>
            <button className="theme-button" onClick={() => setDark(!dark)} aria-label="Toggle theme">{dark ? "☀" : "☾"}</button>
          </div>
        </header>

        <section className="intro">
          <div>
            <p className="eyebrow">YOUR PERSONAL WORKSPACE</p>
            <h1>Make today <span>count.</span></h1>
            <p className="subheading">A little progress each day adds up to big results.</p>
          </div>
          <div className="progress-card">
            <div className="progress-heading"><span>Weekly momentum</span><strong>{progress}%</strong></div>
            <div className="progress-track"><div className="progress-fill" style={{ width: `${progress}%` }} /></div>
            <small>{completed} of {tasks.length} tasks completed</small>
          </div>
        </section>

        <section className="stats-grid">
          <article className="stat-card"><span className="stat-icon violet">▤</span><div><small>Total tasks</small><strong>{tasks.length}</strong></div></article>
          <article className="stat-card"><span className="stat-icon amber">◷</span><div><small>In progress</small><strong>{pending}</strong></div></article>
          <article className="stat-card"><span className="stat-icon green">✓</span><div><small>Completed</small><strong>{completed}</strong></div></article>
        </section>

        {error && <div className="alert" role="alert">{error}<button onClick={() => setError("")}>×</button></div>}

        <section className="workspace">
          <aside className="composer panel">
            <div className="section-heading"><div><p className="eyebrow">PLAN IT OUT</p><h2>{editingId ? "Update task" : "Add a task"}</h2></div><span className="plus-mark">{editingId ? "✎" : "+"}</span></div>
            <form onSubmit={submitTask}>
              <label>Task name<input name="title" value={form.title} onChange={changeField} placeholder="What needs to get done?" required /></label>
              <label>Details <span className="optional">(optional)</span><textarea name="description" value={form.description} onChange={changeField} placeholder="Add a few notes..." rows="3" /></label>
              <div className="form-row">
                <label>Priority<select name="priority" value={form.priority} onChange={changeField}><option>Low</option><option>Medium</option><option>High</option></select></label>
                <label>Due date<input type="date" name="dueDate" value={form.dueDate} onChange={changeField} /></label>
              </div>
              <button className="primary-button" type="submit">{editingId ? "Save changes" : "＋ Create task"}</button>
              {editingId && <button className="cancel-button" type="button" onClick={() => { setEditingId(null); setForm(blankTask); }}>Cancel editing</button>}
            </form>
          </aside>

          <section className="task-area">
            <div className="task-toolbar">
              <div><p className="eyebrow">STAY ON TRACK</p><h2>Your tasks <span className="count-pill">{visibleTasks.length}</span></h2></div>
              <button className="text-button" onClick={clearCompleted}>Clear completed</button>
            </div>
            <div className="filters panel">
              <div className="search-box"><span>⌕</span><input value={search} onChange={event => setSearch(event.target.value)} placeholder="Search your tasks..." /></div>
              <select aria-label="Filter by status" value={status} onChange={event => setStatus(event.target.value)}><option>All</option><option>Open</option><option>Done</option></select>
              <select aria-label="Filter by priority" value={priority} onChange={event => setPriority(event.target.value)}><option>Any priority</option><option>High</option><option>Medium</option><option>Low</option></select>
            </div>

            <div className="task-list">
              {busy ? <div className="empty-state">Loading your tasks...</div> :
                visibleTasks.length === 0 ? <div className="empty-state"><span>✦</span><strong>Nothing on the list</strong><p>Add a task or adjust your filters to see it here.</p></div> :
                visibleTasks.map(task => (
                  <article className={`task-card ${task.completed ? "is-done" : ""}`} key={task.id}>
                    <button className={`check-button ${task.completed ? "checked" : ""}`} onClick={() => toggleTask(task.id)} aria-label="Toggle task">{task.completed ? "✓" : ""}</button>
                    <div className="task-content">
                      <div className="task-title-line"><h3>{task.title}</h3><span className={`priority ${task.priority.toLowerCase()}`}>{task.priority}</span></div>
                      {task.description && <p className="task-description">{task.description}</p>}
                      <div className="task-meta"><span>▣ {prettyDate(task.dueDate)}</span><span className={task.completed ? "done-label" : ""}>{task.completed ? "Completed" : "Open"}</span></div>
                    </div>
                    <div className="task-actions"><button onClick={() => beginEdit(task)} aria-label="Edit task">✎</button><button onClick={() => removeTask(task.id)} aria-label="Delete task">×</button></div>
                  </article>
                ))
              }
            </div>
          </section>
        </section>
        <footer>Keep showing up. Your future self will thank you. <span>TaskFlow © {new Date().getFullYear()}</span></footer>
      </div>
    </main>
  );
}
