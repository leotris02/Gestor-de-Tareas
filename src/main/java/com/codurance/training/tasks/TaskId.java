package com.codurance.training.tasks;

final class TaskId {
    private final String value;
    TaskId(String value) {
        if (!value.matches("[A-Za-z0-9]+")) throw new IllegalArgumentException("Invalid ID.");
        this.value = value;
    }
    @Override public String toString() { return value; }
    @Override public boolean equals(Object other) { return other instanceof TaskId && value.equals(((TaskId) other).value); }
    @Override public int hashCode() { return value.hashCode(); }
}
