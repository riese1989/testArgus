package org.pestov.testargus.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.dtos.response.NotificationTaskResponseDto;
import org.pestov.testargus.entities.TaskType;
import org.pestov.testargus.models.Task;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Map;

import static org.pestov.testargus.entities.TaskType.NOTIFICATION;

@Service
@Slf4j
public class NotificationTaskHandler implements TaskHandler {
    @Override
    public TaskType getType() {
        return NOTIFICATION;
    }

    @Override
    public BaseTaskResponseDto getResponseDto(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        NotificationTaskResponseDto dto = NotificationTaskResponseDto.builder()
                .id(task.getId())
                .message(data.get("message").toString())
                .type(task.getType())
                .executionDate(task.getExecutionDate()).build();

        return dto;
    }

    @Override
    public void executeTask(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        String message = data.get("message").toString();
        String formattedDate = task.getExecutionDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        log.info("[NOTIFICATION] {} : {}", formattedDate, message);
    }
}
