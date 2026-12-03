package com.codurance.training.tasks;

import java.io.*;
import java.time.LocalDate;

/** Pruebas independientes de Maven, reutilizadas desde JUnit. */
final class Checks {
    private static final TaskDate DATE = new TaskDate(LocalDate.of(2026, 12, 4));
    private static void expect(boolean condition) {
        if (!condition) throw new AssertionError("No se cumple el resultado esperado");
    }
    private static String cli(String... commands) {
        StringWriter result = new StringWriter();
        new TaskList(new BufferedReader(new StringReader(String.join("\n", commands) + "\nquit\n")),
                new PrintWriter(result), () -> DATE).run();
        return result.toString();
    }
    static void original() {
        String result = cli("add project p", "add task p tarea", "show", "check 1", "show", "uncheck 1", "show");
        expect(result.contains("[x] 1: tarea"));
        expect(result.indexOf("[ ] 1: tarea") != result.lastIndexOf("[ ] 1: tarea"));
    }
    static void deadlineAndToday() {
        String result = cli("add project p", "add task p pendiente", "add task p hecha", "add task p sinfecha", "deadline 1 2026-12-04", "deadline 2 2026-12-04", "check 2", "today");
        expect(result.contains("pendiente") && !result.contains("hecha") && !result.contains("sinfecha"));
        expect(cli("add project p", "add task p tarea", "deadline 1 2026-02-30").contains("Invalid date"));
    }
    static void idsAndDelete() {
        String result = cli("add project p", "add task-id p 1 primera", "add task p segunda", "add task-id p A1 tercera", "check A1", "delete A1", "view by project", "check A1");
        expect(result.contains("2: segunda") && !result.contains("tercera") && result.contains("Could not find a task with an ID of A1."));
        expect(cli("add project p", "add task-id p A1 una", "add task-id p A1 dos").contains("Duplicate ID"));
    }
    static void views() {
        String result = cli("add project p", "add task p tarde", "add task p pronto", "add task p sinfecha", "deadline 1 2026-12-30", "deadline 2 2026-12-04", "view by deadline");
        expect(result.indexOf("pronto") >= 0 && result.indexOf("pronto") < result.indexOf("tarde") && result.contains("No deadline"));
        expect(cli("add project p", "add task p tarea", "view by date").contains("2026-12-04"));
    }
    static void idValue() {
        expect(new TaskId("A1").equals(new TaskId("A1")));
        expect(!new TaskId("A1").equals(new TaskId("a1")));
        for (String invalid : new String[]{"", "A B", "A-1", "A_1"}) {
            try { new TaskId(invalid); throw new AssertionError("ID aceptado: " + invalid); }
            catch (IllegalArgumentException expected) { }
        }
    }
    static void taskState() {
        Task task = new Task(new TaskId("A1"), new Description("Estudiar"), DATE);
        expect(task.status() == Status.PENDING && task.dueOn(DATE) == DeadlineMatch.NO_MATCH);
        task.assignDeadline(DATE);
        expect(task.dueOn(DATE) == DeadlineMatch.MATCH);
        task.check();
        expect(task.dueOn(DATE) == DeadlineMatch.NO_MATCH);
        task.uncheck();
        expect(task.dueOn(DATE) == DeadlineMatch.MATCH);
    }
    static void board() {
        TaskBoard board = new TaskBoard(() -> DATE);
        ProjectName name = new ProjectName("Clase");
        TaskId id = new TaskId("A1");
        board.addProject(name);
        board.addTask(name, id, new Description("Estudiar"));
        expect(board.require(id).created().matches(DATE) == DeadlineMatch.MATCH);
        board.delete(id);
        expect(board.find(id) == null);
    }
    public static void main(String[] args) {
        original(); deadlineAndToday(); idsAndDelete(); views(); idValue(); taskState(); board();
        System.out.println("7 comprobaciones Java correctas (4 de sistema, 3 unitarias).");
    }
}
