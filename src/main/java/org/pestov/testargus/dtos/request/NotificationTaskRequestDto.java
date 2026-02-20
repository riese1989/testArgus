package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class NotificationTaskRequestDto extends BaseTaskRequestDto {
    private String message;
}