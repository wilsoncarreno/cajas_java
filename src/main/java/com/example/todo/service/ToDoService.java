
package com.example.todo.service;

import com.example.todo.model.Priority;
import com.example.todo.model.Task;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


public class ToDoService {
    private final Map<Integer, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    
    public Task addTask(String title, String description, String priorityStr) {
        Priority priority = Priority.fromString(priorityStr);
        int id = idCounter.getAndIncrement();
        Task t = new Task(id, title, description, priority);
        tasks.put(id, t);
        return t;
    }

    
    public List<Task> listAll() {
        return tasks.values().stream()
                .sorted(Comparator.comparingInt(Task::getId))
                .collect(Collectors.toList());
    }

   
    public List<Task> listByPriority(String priorityStr) {
        Priority p = Priority.fromString(priorityStr);
        return tasks.values().stream()
                .filter(t -> t.getPriority() == p)
                .sorted(Comparator.comparingInt(Task::getId))
                .collect(Collectors.toList());
    }

 
    public List<Task> listByState(boolean completed) {
        return tasks.values().stream()
                .filter(t -> t.isCompleted() == completed)
                .sorted(Comparator.comparingInt(Task::getId))
                .collect(Collectors.toList());
    }

    
    public Task completeTask(int id) {
        Task t = tasks.get(id);
        if (t == null) throw new NoSuchElementException("ID no existe: " + id);
        t.setCompleted(true);
        return t;
    }

   
    public Task deleteTask(int id) {
        Task removed = tasks.remove(id);
        if (removed == null) throw new NoSuchElementException("ID no existe: " + id);
        return removed;
    }

    
    public int internalCount() {
        return tasks.size();
    }

    public void clearAll() {
        tasks.clear();
        idCounter.set(1);
    }
}