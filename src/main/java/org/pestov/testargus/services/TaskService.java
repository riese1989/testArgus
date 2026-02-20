package org.pestov.testargus.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.pestov.testargus.dtos.request.BaseTaskRequestDto;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.entities.TaskType;
import org.pestov.testargus.models.Task;
import org.pestov.testargus.repositories.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TaskService {
    private final Map<TaskType, TaskHandler> handlers;
    private final TaskRepository taskRepository;

    public TaskService(List<TaskHandler> handlerList, TaskRepository taskRepository) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(TaskHandler::getType, Function.identity()));
        this.taskRepository = taskRepository;
    }

    public BaseTaskResponseDto create(BaseTaskRequestDto taskDto) throws JsonProcessingException {
        TaskHandler handler = getHandler(taskDto.getType());
        Task task = new Task();

        task.setType(taskDto.getType());
        task.setExecutionDate(taskDto.getExecutionDate());
        task.setRaw(new ObjectMapper().registerModule(new JavaTimeModule()).writeValueAsString(taskDto));

        Task createdTask = taskRepository.save(task);

        return handler.getResponseDto(createdTask);
    }

    public List<BaseTaskResponseDto> getAll() {
        return taskRepository.findAll().stream()
                .map(task -> {
                    try {
                        return handlers.get(task.getType()).getResponseDto(task);
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                })
                .collect(Collectors.toList());
    }

    public BaseTaskResponseDto findById(Long id) {
        return taskRepository.findById(id).map(task -> {
            try {
                return handlers.get(task.getType()).getResponseDto(task);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }).orElseThrow(() -> new RuntimeException(String.format("Task with id %s not found", id)));
    }

    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    public void executeTasks() {
        LocalDateTime minuteAgo = LocalDateTime.now(Clock.systemUTC()).minusMinutes(1);

        taskRepository.findAllByExecutionDateAfter(minuteAgo).forEach(task -> {
            TaskHandler handler = getHandler(task.getType());
            try {
                handler.executeTask(task);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private TaskHandler getHandler(TaskType type) {
        TaskHandler handler = handlers.get(type);

        if(handler == null) {
            throw new RuntimeException("No handler for task type: " + type);
        }

        return handler;
    }
}

