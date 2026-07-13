package ru.alfabank.homework10.TaskTracker;

public class Task {
    private String taskName;
    private boolean taskStatus = false;

    private void markAsDone(boolean taskStatus) {
        this.taskStatus = true;
    }

}
