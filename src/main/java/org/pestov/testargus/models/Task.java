package org.pestov.testargus.models;

import lombok.Data;
import org.pestov.testargus.entities.TaskType;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "raw")
    private String raw;

    @Enumerated(EnumType.STRING)
    @Column(name = "task_type")
    private TaskType type;

    @Column(name = "execution_date")
    private LocalDateTime executionDate;
}
