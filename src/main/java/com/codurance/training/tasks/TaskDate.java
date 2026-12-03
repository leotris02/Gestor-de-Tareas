package com.codurance.training.tasks;

import java.time.LocalDate;
final class TaskDate implements Comparable<TaskDate> {
    private final LocalDate value;
    TaskDate(LocalDate value) { this.value = value; }
    @Override public int compareTo(TaskDate other) { return value.compareTo(other.value); }
    @Override public String toString() { return value.toString(); }
}
