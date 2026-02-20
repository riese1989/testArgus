package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class EmployeeTransferTaskRequestDto extends BaseTaskRequestDto {
    private Long employeeId;
    private Long departmentId;
}

