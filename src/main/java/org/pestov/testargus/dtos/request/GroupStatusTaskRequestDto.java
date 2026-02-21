package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.pestov.testargus.enums.GroupStatus;

import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = true)
public class GroupStatusTaskRequestDto extends BaseTaskRequestDto {
    @NotNull
    private Long groupId;
    @NotNull
    private GroupStatus groupStatus;
}
