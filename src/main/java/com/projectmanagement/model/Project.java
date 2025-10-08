package com.projectmanagement.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;
    private String status; // e.g., NEW, IN_PROGRESS, COMPLETED

    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;
}
