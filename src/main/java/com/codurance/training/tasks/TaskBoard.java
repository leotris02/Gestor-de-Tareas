package com.codurance.training.tasks;

import java.util.LinkedHashMap;
import java.util.Map;
final class TaskBoard {
    private final Map<ProjectName, Project> projects = new LinkedHashMap<>();
    private long lastId;
    void addProject(ProjectName name) { projects.put(name, new Project(name)); }
    void addTask(ProjectName name, Description description) {
        Project project = projects.get(name);
        if (project == null) throw new IllegalArgumentException("Could not find a project with the name \"" + name + "\".");
        project.add(new Task(new TaskId(Long.toString(++lastId)), description));
    }
    Task find(TaskId id) {
        for (Project project : projects.values()) { Task task = project.find(id); if (task != null) return task; }
        return null;
    }
    Task require(TaskId id) { Task task = find(id); if (task == null) throw new IllegalArgumentException("Could not find a task with an ID of " + id + "."); return task; }
    void visitTasks(TaskVisitor visitor) { visit(project -> project.visit(visitor)); }
    void visit(ProjectVisitor visitor) { for (Project project : projects.values()) visitor.visit(project); }
}
