package org.pestov.testargus.dtos.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Data;
import lombok.Getter;
import org.pestov.testargus.enums.TaskType;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Getter
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = EmployeeTransferTaskRequestDto.class, name = "EMPLOYEE_TRANSFER"),
        @JsonSubTypes.Type(value = GroupStatusTaskRequestDto.class, name = "GROUP_STATUS_UPDATE"),
        @JsonSubTypes.Type(value = NotificationTaskRequestDto.class, name = "NOTIFICATION")
})
public abstract class BaseTaskRequestDto {
    @NotNull
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private TaskType type;

    @Future
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime executionDate;
}
