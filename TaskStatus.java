package org.example;

public enum TaskStatus {
    PENDING,       // Задача не начата
    IN_PROGRESS,  // Задача в процессе
    COMPLETED;   // Задача выполнена

    public static TaskStatus getTaskStatus(int id) {
        switch (id) {
            case 1:
                return PENDING;
            case 2:
                return IN_PROGRESS;
            case 3:
                return COMPLETED;
            default:
                return null;
        }
    }
}
