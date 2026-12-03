package com.codurance.training.tasks;

final class SystemCalendar implements CalendarSource {
    public TaskDate today() { return new TaskDate(java.time.LocalDate.now()); }
}
