package org.example;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.List;

public class TaskManager {
    private final Set<String> COMMANDS = Set.of("1", "2", "3", "4", "5", "0");
    private final TaskHandler handler;
    public final Scanner console;

    public TaskManager(TaskHandler handler) {
        this.handler = handler;
        this.console = new Scanner(System.in);
    }

    private static void handleExit() {
        TaskPrinter.handleExit();
        System.exit(0);
    }

    private void handleAddTask() {
        TaskPrinter.titleOfTask();
        String title = console.nextLine();
        TaskPrinter.descriptionOfTask();
        String description = console.nextLine();
        while (true) {
            try {
                TaskPrinter.deadLine();
                int days = Integer.parseInt(console.nextLine());
                LocalDateTime deadline = LocalDateTime.now().plusDays(days);
                Priority priority = requestPriorityFromUser();
                TaskStatus status = requestStatusFromUser();
                Task newTask = new Task(title, description, deadline, priority, status);
                handler.handleNewTask(newTask);
                TaskPrinter.taskAdded();
                break;
            } catch (NumberFormatException e) {
                TaskPrinter.notText();
            }
        }

    }

    private Priority requestPriorityFromUser() {
        while (true) {
            TaskPrinter.priority();
            try {
                int input = Integer.parseInt(console.nextLine());
                Priority priority = Priority.getPriority(input);
                if (priority != null) {
                    return priority;
                }
                TaskPrinter.correctPoint();
            } catch (NumberFormatException e) {
                TaskPrinter.notText();
            }
        }
    }

    private void handleChangePriority() {
        if (handler.isEmpty()) {
            TaskPrinter.isTaskListEmpty();
            return;
        }
        while (true) {
            Optional<Task> taskOptional = requestTaskFromUser();
            if (taskOptional.isEmpty()) {
                continue;
            }
            Priority newPriority = requestPriorityFromUser();

            if (handler.changePriority(taskOptional.get().getId(), newPriority)) {
                TaskPrinter.setPriority();
                break;
            }
        }
    }

    private void handleShowTasks() {
        if (handler.isEmpty()) {
            TaskPrinter.isTaskListEmpty();
            return;
        }
        TaskPrinter.printTask(handler.getTasks());
    }

    private void handleDeleteTask() {
        if (handler.isEmpty()) {
            TaskPrinter.isTaskListEmpty();
            return;
        }
        while (true) {
            Optional<Task> taskOptional = requestTaskFromUser();
            if (taskOptional.isEmpty()) {
                continue;
            }
            if (handler.deleteTask(taskOptional.get().getId())) {
                TaskPrinter.delTask();
                break;
            }
        }
    }

    private void handleChangeStatus() {
        if (handler.isEmpty()) {
            TaskPrinter.isTaskListEmpty();
            return;
        }
        while (true) {
            Optional<Task> taskOptional = requestTaskFromUser();
            if (taskOptional.isEmpty()) {
                continue;
            }
            TaskStatus newTaskStatus = requestStatusFromUser();
            if (handler.changeStatus(taskOptional.get().getId(), newTaskStatus)) {
                TaskPrinter.setStatus();
                break;
            }
        }
    }

    private Optional<Task> requestTaskFromUser() {
        TaskPrinter.printTask(handler.getTasks());
        TaskPrinter.setNum();
        try {
            int taskNumber = Integer.parseInt(console.nextLine());
            Optional<Task> found = handler.findTaskById(taskNumber);
            if (found.isEmpty()) {
                TaskPrinter.noTask();
            }
            return found;
        } catch (NumberFormatException e) {
            TaskPrinter.notText();
            return Optional.empty();
        }
    }

    private TaskStatus requestStatusFromUser() {
        while (true) {
            TaskPrinter.status();
            try {
                int input = Integer.parseInt(console.nextLine());
                TaskStatus status = TaskStatus.getTaskStatus(input);
                if (status != null) {
                    return status;
                }
                TaskPrinter.correctPoint();

            } catch (NumberFormatException e) {
                TaskPrinter.notText();
            }
        }
    }

    public void start() {
        while (true) {
            TaskPrinter.printMenu();
            String inputTask = console.nextLine();
            if (!COMMANDS.contains(inputTask)) {
                TaskPrinter.correctPoint();
                continue;
            }
            int command = Integer.parseInt(inputTask);
            switch (command) {
                case 0:
                    handleExit();
                    break;
                case 1:
                    handleAddTask();
                    break;
                case 2:
                    handleShowTasks();
                    break;
                case 3:
                    handleDeleteTask();
                    break;
                case 4:
                    handleChangeStatus();
                    break;
                case 5:
                    handleChangePriority();
                    break;
                default:
                    TaskPrinter.correctPoint();
            }
        }
    }
}



