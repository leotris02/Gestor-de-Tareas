package com.codurance.training.tasks;

import java.io.PrintWriter;
import java.util.*;
import java.util.function.Function;
final class DateView implements TaskView {
    private final PrintWriter out;
    private final TaskPrinter printer;
    private final Function<Task, TaskDate> date;
    DateView(PrintWriter out, TaskPrinter printer, Function<Task, TaskDate> date) { this.out = out; this.printer = printer; this.date = date; }
    public void display(TaskBoard board) {
        Map<TaskDate, List<Task>> groups = new TreeMap<>();
        List<Task> undated = new ArrayList<>();
        board.visitTasks((name, task) -> {
            TaskDate key = date.apply(task);
            if (key == null) undated.add(task);
            else groups.computeIfAbsent(key, k -> new ArrayList<>()).add(task);
        });
        groups.forEach((key, tasks) -> { out.println(key); tasks.forEach(printer::print); out.println(); });
        if (!undated.isEmpty()) { out.println("No deadline"); undated.forEach(printer::print); out.println(); }
    }
}
