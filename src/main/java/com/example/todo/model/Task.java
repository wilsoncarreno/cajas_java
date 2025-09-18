package com.example.todo.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Task {
    private static final AtomicInteger COUNTER = new AtomicInteger(0);

    private final int id;
    private String titulo;
    private String descripcion;
    private Priority prioridad;
    private boolean completada;

    // Constructor compatible con ToDoService
    public Task(int id, String titulo, String descripcion, Priority prioridad) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad no puede ser nula");
        }
        this.id = id; // Usar el id proporcionado por ToDoService
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false;
    }

    // Constructor original (opcional, para mantener compatibilidad con otros usos)
    public Task(String titulo, String descripcion, Priority prioridad) {
        this(COUNTER.incrementAndGet(), titulo, descripcion, prioridad);
    }

    // Getters requeridos por ToDoService
    public int getId() {
        return id;
    }

    public String getTitle() {
        return titulo;
    }

    public String getDescription() {
        return descripcion;
    }

    public Priority getPriority() { // Requerido por ToDoService
        return prioridad;
    }

    public boolean isCompleted() { // Requerido por ToDoService
        return completada;
    }

    // Getters en español (para mantener consistencia)
    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Priority getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    // Setters
    public void setTitle(String titulo) { // Para ToDoService (opcional)
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public void setDescription(String descripcion) { // Para ToDoService (opcional)
        this.descripcion = descripcion;
    }

    public void setPriority(Priority prioridad) { // Para ToDoService (opcional)
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad no puede ser nula");
        }
        this.prioridad = prioridad;
    }

    public void setCompleted(boolean completed) { // Requerido por ToDoService
        this.completada = completed;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setPrioridad(Priority prioridad) {
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad no puede ser nula");
        }
        this.prioridad = prioridad;
    }

    public void marcarComoCompletada() {
        this.completada = true;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", prioridad=" + prioridad +
                ", completada=" + completada +
                '}';
    }
}