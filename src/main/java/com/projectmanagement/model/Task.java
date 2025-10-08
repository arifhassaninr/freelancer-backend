package com.projectmanagement.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;
    private String status; // TO_DO, IN_PROGRESS, DONE

    @ManyToOne
    @JoinColumn(name="project_id")
    private Project project;
}
