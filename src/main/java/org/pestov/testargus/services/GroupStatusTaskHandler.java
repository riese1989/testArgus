package org.pestov.testargus.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.dtos.response.GroupStatusTaskResponseDto;
import org.pestov.testargus.entities.GroupStatus;
import org.pestov.testargus.entities.TaskType;
import org.pestov.testargus.models.Task;
import org.springframework.stereotype.Service;

import java.util.Map;

import static org.pestov.testargus.entities.TaskType.GROUP_STATUS_UPDATE;

@Service
@Slf4j
public class GroupStatusTaskHandler implements TaskHandler {

    @Override
    public TaskType getType() {
        return GROUP_STATUS_UPDATE;
    }

    @Override
    public BaseTaskResponseDto getResponseDto(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        GroupStatusTaskResponseDto dto = GroupStatusTaskResponseDto.builder()
                .id(task.getId())
                .groupId(Long.valueOf(data.get("groupId").toString()))
                .groupStatus(GroupStatus.valueOf(data.get("groupStatus").toString()))
                .type(task.getType())
                .executionDate(task.getExecutionDate()).build();

        return dto;
    }

    @Override
    public void executeTask(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        Long groupId = Long.valueOf(data.get("groupId").toString());
        GroupStatus groupStatus = GroupStatus.valueOf(data.get("groupStatus").toString());

        log.info("Status of group with id {} has been changed to {}", groupId, groupStatus);
    }
}
