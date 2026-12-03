package com.codurance.training.tasks;

import java.io.*;
public final class TaskList {
    private final CalendarSource calendar;
    private final TaskBoard board;
    private final BufferedReader in;
    private final PrintWriter out;
    public TaskList() { this(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out)); }
    TaskList(BufferedReader in, PrintWriter out) { this(in, out, new SystemCalendar()); }
    TaskList(BufferedReader in, PrintWriter out, CalendarSource calendar) {
        this.in = in;
        this.out = out;
        this.calendar = calendar;
        this.board = new TaskBoard(calendar);
    }
    public static void main(String[] args) throws Exception { new TaskList().run(); }
    public void run() {
        try {
            while (true) {
                out.print("> "); out.flush();
                String line = in.readLine();
                if (line == null || line.equals("quit")) return;
                try { execute(line); } catch (IllegalArgumentException e) { out.println(e.getMessage()); }
            }
        } catch (IOException e) { throw new RuntimeException(e); }
    }
    private void execute(String line) {
        String[] parts = line.split(" ", 2);
        String rest = parts.length == 2 ? parts[1] : "";
        switch (parts[0]) {
            case "delete": board.delete(new TaskId(rest)); break;
            case "today": today(); break;
            case "deadline": deadline(rest); break;
            case "show": show(); break;
            case "view": view(rest); break;
            case "add": add(rest); break;
            case "check": board.require(new TaskId(rest)).check(); break;
            case "uncheck": board.require(new TaskId(rest)).uncheck(); break;
            case "help": help(); break;
            default: out.println("I don't know what the command \"" + parts[0] + "\" is.");
        }
    }
    private void today() { TaskDate date = calendar.today(); board.visitTasks((name, task) -> { if (task.dueOn(date) == DeadlineMatch.MATCH) print(task); }); }
    private void deadline(String rest) {
        String[] parts = rest.split(" ", 2);
        if (parts.length != 2) throw new IllegalArgumentException("Use deadline <ID> <YYYY-MM-DD>.");
        try { board.require(new TaskId(parts[0])).assignDeadline(new TaskDate(java.time.LocalDate.parse(parts[1]))); }
        catch (java.time.format.DateTimeParseException e) { throw new IllegalArgumentException("Invalid date. Use YYYY-MM-DD."); }
    }
    private void view(String rest) {
        java.util.Map<String, TaskView> views = new java.util.LinkedHashMap<>();
        views.put("by project", new ProjectView(out, this::print));
        views.put("by date", new DateView(out, this::print, Task::created));
        views.put("by deadline", new DateView(out, this::print, Task::deadline));
        TaskView view = views.get(rest);
        if (view == null) throw new IllegalArgumentException("Unknown view.");
        view.display(board);
    }
    private void show() { new ProjectView(out, this::print).display(board); }
    private void print(Task task) { out.printf("    [%c] %s: %s%s%n", task.status() == Status.DONE ? 'x' : ' ', task.id(), task.description(), task.deadline() == null ? "" : " (deadline: " + task.deadline() + ")"); }
    private void add(String rest) {
        String[] parts = rest.split(" ", 2);
        if (parts.length != 2) throw new IllegalArgumentException("Invalid add command.");
        if (parts[0].equals("project")) board.addProject(new ProjectName(parts[1]));
        else if (parts[0].equals("task")) {
            String[] task = parts[1].split(" ", 2);
            if (task.length != 2) throw new IllegalArgumentException("Invalid task command.");
            board.addTask(new ProjectName(task[0]), new Description(task[1]));
        } else if (parts[0].equals("task-id")) {
            String[] task = parts[1].split(" ", 3);
            if (task.length != 3) throw new IllegalArgumentException("Use add task-id <project> <ID> <description>.");
            board.addTask(new ProjectName(task[0]), new TaskId(task[1]), new Description(task[2]));
        }
    }
    private void help() { out.println("Commands:\n  view by project\n  view by date\n  view by deadline\n  deadline <ID> <YYYY-MM-DD>\n  today\n  delete <ID>\n  add task-id <project> <ID> <description>\n  add project <project name>\n  add task <project name> <task description>\n  check <task ID>\n  uncheck <task ID>\n  quit\n"); }
}
