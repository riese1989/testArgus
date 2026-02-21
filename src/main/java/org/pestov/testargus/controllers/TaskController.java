package org.pestov.testargus.controllers;

import lombok.extern.slf4j.Slf4j;
import org.pestov.testargus.dtos.request.BaseTaskRequestDto;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.services.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@Slf4j
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<BaseTaskResponseDto> createTask(@Valid @RequestBody BaseTaskRequestDto request) {
        try {
            BaseTaskResponseDto dto = taskService.create(request);

            return new ResponseEntity<>(dto, CREATED);
        } catch (Exception e) {
            log.error(e.getMessage());

            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<BaseTaskResponseDto>> getTasks() {
        try {
            List<BaseTaskResponseDto> dtos = taskService.getAll();

            return new ResponseEntity<>(dtos, OK);
        } catch (Exception e) {
            log.error(e.getMessage());

            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseTaskResponseDto> getTaskById(@PathVariable final Long id) {
        try {
            var user = taskService.findById(id);

            return new ResponseEntity<>(user, OK);
        }
        catch (Exception e) {
            log.error(e.getMessage());

            return new ResponseEntity<>(NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(@PathVariable final Long id) {
        try {
            taskService.deleteById(id);

            return new ResponseEntity<>(NO_CONTENT);
        }
        catch (Exception e) {
            log.error(e.getMessage());

            return new ResponseEntity<>(NOT_FOUND);
        }
    }
}
