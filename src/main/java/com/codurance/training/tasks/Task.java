package com.codurance.training.tasks;

public final class Task {
    private final TaskId id;
    private final Description description;
    private Status status = Status.PENDING;
    Task(TaskId id, Description description) { this.id = id; this.description = description; }
    TaskId id() { return id; }
    Description description() { return description; }
    Status status() { return status; }
    void check() { status = Status.DONE; }
    void uncheck() { status = Status.PENDING; }
}
