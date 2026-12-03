package com.codurance.training.tasks;

public final class Task {
    private final TaskId id;
    private final Description description;
    private TaskDate deadline;
    private Status status = Status.PENDING;
    Task(TaskId id, Description description) { this.id = id; this.description = description; }
    TaskId id() { return id; }
    Description description() { return description; }
    Status status() { return status; }
    Status dueOn(TaskDate date) { return status == Status.PENDING && deadline != null && deadline.compareTo(date) == 0 ? Status.PENDING : Status.DONE; }
    TaskDate deadline() { return deadline; }
    void assignDeadline(TaskDate date) { deadline = date; }
    void check() { status = Status.DONE; }
    void uncheck() { status = Status.PENDING; }
}
