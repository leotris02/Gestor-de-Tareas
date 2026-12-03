package com.codurance.training.tasks;

final class Description {
    private final String value;
    Description(String value) { this.value = value; }
    @Override public String toString() { return value; }
}
