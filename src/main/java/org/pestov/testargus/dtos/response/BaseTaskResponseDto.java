package org.pestov.testargus.dtos.response;

import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.pestov.testargus.entities.TaskType;

import java.time.LocalDateTime;

@Data
@SuperBuilder
public class BaseTaskResponseDto {
    private Long id;
    private TaskType type;
    private LocalDateTime executionDate;
}
