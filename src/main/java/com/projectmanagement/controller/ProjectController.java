package com.projectmanagement.controller;

import com.projectmanagement.model.Project;
import com.projectmanagement.model.Client;
import com.projectmanagement.repository.ProjectRepository;
import com.projectmanagement.repository.ClientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectRepository projectRepository;
    private final ClientRepository clientRepository;

    public ProjectController(ProjectRepository projectRepository, ClientRepository clientRepository) {
        this.projectRepository = projectRepository;
        this.clientRepository = clientRepository;
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        // Optional: validate client exists
        if(project.getClient() != null) {
            Client client = clientRepository.findById(project.getClient().getId())
                    .orElseThrow(() -> new RuntimeException("Client not found"));
            project.setClient(client);
        }
        return projectRepository.save(project);
    }

    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Integer id, @RequestBody Project projectDetails) {
        Project project = projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        project.setName(projectDetails.getName());
        project.setDescription(projectDetails.getDescription());
        project.setStatus(projectDetails.getStatus());

        if(projectDetails.getClient() != null) {
            Client client = clientRepository.findById(projectDetails.getClient().getId())
                    .orElseThrow(() -> new RuntimeException("Client not found"));
            project.setClient(client);
        }

        return projectRepository.save(project);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Integer id) {
        projectRepository.deleteById(id);
        return "Project deleted successfully";
    }
}
