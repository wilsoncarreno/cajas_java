
package com.example.todo.model;

public enum Priority {
    HIGH, MEDIUM, LOW;

    public static Priority fromString(String s) {
        if (s == null) throw new IllegalArgumentException("Priority cannot be null");
        switch (s.trim().toLowerCase()) {
            case "alta":
            case "high":
                return HIGH;
            case "media":
            case "medium":
                return MEDIUM;
            case "baja":
            case "low":
                return LOW;
            default:
                throw new IllegalArgumentException("Prioridad inválida: " + s);
        }
    }
}
