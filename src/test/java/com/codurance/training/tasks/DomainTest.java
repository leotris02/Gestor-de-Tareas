package com.codurance.training.tasks;

import org.junit.Test;

public final class DomainTest {
    @Test public void idValue() { Checks.idValue(); }
    @Test public void taskState() { Checks.taskState(); }
    @Test public void board() { Checks.board(); }
}
