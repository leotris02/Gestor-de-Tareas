package com.codurance.training.tasks;

import org.junit.Test;

public final class ApplicationTest {
    @Test public void original() { Checks.original(); }
    @Test public void deadlineAndToday() { Checks.deadlineAndToday(); }
    @Test public void idsAndDelete() { Checks.idsAndDelete(); }
    @Test public void views() { Checks.views(); }
}
