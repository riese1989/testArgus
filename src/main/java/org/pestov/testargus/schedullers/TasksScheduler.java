package org.pestov.testargus.schedullers;

import org.pestov.testargus.services.TaskService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TasksScheduler {
    private final TaskService taskService;

    public TasksScheduler(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedDelay = 60000)
    public void runTasks() {
        taskService.executeTasks();
    }
}
