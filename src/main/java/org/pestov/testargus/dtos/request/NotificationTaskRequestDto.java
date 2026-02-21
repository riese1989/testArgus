package org.pestov.testargus.dtos.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;

@Data
@EqualsAndHashCode(callSuper = true)
public class NotificationTaskRequestDto extends BaseTaskRequestDto {
    @NotNull
    private String message;
}