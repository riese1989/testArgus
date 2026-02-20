package org.pestov.testargus.dtos.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class EmployeeTransferTaskResponseDto extends BaseTaskResponseDto {
    private Long employeeId;
    private Long departmentId;
}

