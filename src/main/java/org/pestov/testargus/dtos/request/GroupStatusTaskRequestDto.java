package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.pestov.testargus.entities.GroupStatus;

@Data
@EqualsAndHashCode(callSuper = true)
public class GroupStatusTaskRequestDto extends BaseTaskRequestDto {
    private Long groupId;
    private GroupStatus groupStatus;
}
