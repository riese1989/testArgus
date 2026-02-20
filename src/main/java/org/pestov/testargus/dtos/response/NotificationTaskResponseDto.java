package org.pestov.testargus.dtos.response;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import org.pestov.testargus.dtos.request.BaseTaskRequestDto;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class NotificationTaskResponseDto extends BaseTaskResponseDto {
    private String message;
}