package com.codurance.training.tasks;

public final class Task {
    private final TaskId id;
    private final Description description;
    private final TaskDate created;
    private TaskDate deadline;
    private Status status = Status.PENDING;
    Task(TaskId id, Description description, TaskDate created) { this.id = id; this.description = description; this.created = created; }
    TaskDate created() { return created; }
    TaskId id() { return id; }
    Description description() { return description; }
    Status status() { return status; }
    DeadlineMatch dueOn(TaskDate date) { return status == Status.PENDING && deadline != null && deadline.matches(date) == DeadlineMatch.MATCH ? DeadlineMatch.MATCH : DeadlineMatch.NO_MATCH; }
    TaskDate deadline() { return deadline; }
    void assignDeadline(TaskDate date) { deadline = date; }
    void check() { status = Status.DONE; }
    void uncheck() { status = Status.PENDING; }
}
