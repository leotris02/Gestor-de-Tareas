package com.codurance.training.tasks;

import java.io.PrintWriter;
final class ProjectView implements TaskView {
    private final PrintWriter out;
    private final TaskPrinter printer;
    ProjectView(PrintWriter out, TaskPrinter printer) { this.out = out; this.printer = printer; }
    public void display(TaskBoard board) { board.visit(project -> { out.println(project.name()); project.visit((name, task) -> printer.print(task)); out.println(); }); }
}
