package org.pestov.testargus.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.pestov.testargus.dtos.response.BaseTaskResponseDto;
import org.pestov.testargus.dtos.response.EmployeeTransferTaskResponseDto;
import org.pestov.testargus.entities.TaskType;
import org.pestov.testargus.models.Task;
import org.springframework.stereotype.Service;

import java.util.Map;

import static org.pestov.testargus.entities.TaskType.EMPLOYEE_TRANSFER;

@Service
@Slf4j
public class EmployeeTransferTaskHandler implements TaskHandler {

    @Override
    public TaskType getType() {
        return EMPLOYEE_TRANSFER;
    }

    @Override
    public BaseTaskResponseDto getResponseDto(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        EmployeeTransferTaskResponseDto dto = EmployeeTransferTaskResponseDto.builder()
                .id(task.getId())
                .employeeId(Long.valueOf(data.get("employeeId").toString()))
                .departmentId(Long.valueOf(data.get("departmentId").toString()))
                .type(task.getType())
                .executionDate(task.getExecutionDate()).build();

        return dto;
    }

    @Override
    public void executeTask(Task task) throws JsonProcessingException {
        Map<String, Object> data = parseRawData(task);

        Long employeeId = Long.valueOf(data.get("employeeId").toString());
        Long departmentId = Long.valueOf(data.get("departmentId").toString());

        log.info("Employee {} transferred to department {}", employeeId, departmentId);
    }
}
