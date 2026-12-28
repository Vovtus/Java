package org.example;

public enum Priority {
    LOW,
    MEDIUM,
    HIGH;

    public static Priority getPriority(int id) {
        switch (id) {
            case 1:
                return LOW;
            case 2:
                return MEDIUM;
            case 3:
                return HIGH;

            default:
                return null;
        }
    }
}