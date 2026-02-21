package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = true)
public class EmployeeTransferTaskRequestDto extends BaseTaskRequestDto {
    @NotNull
    private Long employeeId;
    @NotNull
    private Long departmentId;
}

