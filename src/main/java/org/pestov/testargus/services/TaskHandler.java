package org.pestov.testargus.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.entities.TaskType;
import org.pestov.testargus.models.Task;

import java.util.Map;

public interface TaskHandler {
    TaskType getType();
    BaseTaskResponseDto getResponseDto(Task task) throws JsonProcessingException;
    void executeTask(Task task) throws JsonProcessingException;

    default Map<String, Object> parseRawData(Task task) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper(); // В идеале вынести в бин, см. ниже
        return mapper.readValue(task.getRaw(), Map.class);
    }
}
