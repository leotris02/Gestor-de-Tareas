package com.codurance.training.tasks;

final class ProjectName {
    private final String value;
    ProjectName(String value) { this.value = value; }
    @Override public String toString() { return value; }
    @Override public boolean equals(Object other) { return other instanceof ProjectName && value.equals(((ProjectName) other).value); }
    @Override public int hashCode() { return value.hashCode(); }
}
