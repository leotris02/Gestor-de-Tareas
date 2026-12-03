package com.codurance.training.tasks;

import java.util.ArrayList;
import java.util.List;
final class Project {
    private final ProjectName name;
    private final List<Task> tasks = new ArrayList<>();
    Project(ProjectName name) { this.name = name; }
    ProjectName name() { return name; }
    void add(Task task) { tasks.add(task); }
    void visit(TaskVisitor visitor) { for (Task task : tasks) visitor.visit(name, task); }
    void remove(Task task) { tasks.remove(task); }
    Task find(TaskId id) { for (Task task : tasks) if (task.id().equals(id)) return task; return null; }
}
