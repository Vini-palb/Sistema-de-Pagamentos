package com.techvision.controller;

import com.techvision.model.Project;
import com.techvision.service.ProjectService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/name/{name}")
    public List<Project> findByName(@PathVariable String name) {
        return service.searchByName(name);
    }

    @GetMapping("/status/{status}")
    public List<Project> findByStatus(@PathVariable String status) {
        return service.searchByStatus(status);
    }
}