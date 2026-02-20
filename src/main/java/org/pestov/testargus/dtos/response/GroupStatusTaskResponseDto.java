package org.pestov.testargus.dtos.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import org.pestov.testargus.entities.GroupStatus;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class GroupStatusTaskResponseDto extends BaseTaskResponseDto {
    private Long groupId;
    private GroupStatus groupStatus;
}
