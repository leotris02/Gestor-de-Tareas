package com.codurance.training.tasks;

import java.io.*;
public final class TaskList {
    private final CalendarSource calendar = new SystemCalendar();
    private final TaskBoard board = new TaskBoard();
    private final BufferedReader in;
    private final PrintWriter out;
    public TaskList() { this(new BufferedReader(new InputStreamReader(System.in)), new PrintWriter(System.out)); }
    TaskList(BufferedReader in, PrintWriter out) { this.in = in; this.out = out; }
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
            case "add": add(rest); break;
            case "check": board.require(new TaskId(rest)).check(); break;
            case "uncheck": board.require(new TaskId(rest)).uncheck(); break;
            case "help": help(); break;
            default: out.println("I don't know what the command \"" + parts[0] + "\" is.");
        }
    }
    private void today() { TaskDate date = calendar.today(); board.visitTasks((name, task) -> { if (task.dueOn(date) == Status.PENDING) print(task); }); }
    private void deadline(String rest) {
        String[] parts = rest.split(" ", 2);
        if (parts.length != 2) throw new IllegalArgumentException("Use deadline <ID> <YYYY-MM-DD>.");
        try { board.require(new TaskId(parts[0])).assignDeadline(new TaskDate(java.time.LocalDate.parse(parts[1]))); }
        catch (java.time.format.DateTimeParseException e) { throw new IllegalArgumentException("Invalid date. Use YYYY-MM-DD."); }
    }
    private void show() { board.visit(project -> { out.println(project.name()); project.visit((name, task) -> print(task)); out.println(); }); }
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
    private void help() { out.println("Commands:\n  show\n  add project <project name>\n  add task <project name> <task description>\n  check <task ID>\n  uncheck <task ID>\n"); }
}
