package com.codurance.training.tasks;

import java.time.LocalDate;
final class TaskDate implements Comparable<TaskDate> {
    private final LocalDate value;
    TaskDate(LocalDate value) { this.value = value; }
    DeadlineMatch matches(TaskDate other) { return value.equals(other.value) ? DeadlineMatch.MATCH : DeadlineMatch.NO_MATCH; }
    @Override public int compareTo(TaskDate other) { return value.compareTo(other.value); }
    @Override public String toString() { return value.toString(); }
}
