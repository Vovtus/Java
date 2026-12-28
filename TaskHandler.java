package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


class TaskHandler {
    private int nextId = 1;


    private List<Task> tasks;

    public TaskHandler() {
        this.tasks = new ArrayList<>();
    }


    public void handleNewTask(Task task) {// Добавляем задачу если 1
        task.setId(nextId);
        nextId++;
        tasks.add(task);
    }

    public List<Task> getTasks() {// возвращаем список задач, если 2
        return List.copyOf(tasks);

    }

    public int getSize() {         // получаем колличество задач в списке.
        int listSize = tasks.size();
        return listSize;
    }

    public Optional<Task> findTaskById(int id) {// Ищем нужную задачу по id
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    public boolean deleteTask(int id) {// Удаляем задачу по id если 3
        return tasks.removeIf(task -> task.getId() == id);
    }

    public boolean changeStatus(int id, TaskStatus newStatus) { // Помечаем задачу как выполненную если 4
        return findTaskById(id).map(task -> {
            task.setTaskStatus(newStatus);
            return true;
        }).orElse(false);

    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    public boolean changePriority(int id, Priority newPriority) {
        return findTaskById(id).map(task -> {
            task.setPriority(newPriority);
            return true;
        }).orElse(false);
    }

}



