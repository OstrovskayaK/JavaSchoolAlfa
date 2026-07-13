package ru.alfabank.homework10.TaskTracker;

public class Task {
    private String taskName;
    private boolean taskStatus;

 public Task(String taskName) {
     this.taskName = taskName;
     this.taskStatus = false;
 }

    private void markAsDone() {
        this.taskStatus = true;
    }

    private boolean getStatus() {
     return this.taskStatus;
    }

}
