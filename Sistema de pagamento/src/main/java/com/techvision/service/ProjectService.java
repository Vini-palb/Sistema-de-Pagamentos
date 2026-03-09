package com.techvision.service;

import com.techvision.model.Project;
import com.techvision.repository.ProjectRepository;
import com.techvision.strategy.ProjectSearchStrategy;
import com.techvision.strategy.SearchByNameStrategy;
import com.techvision.strategy.SearchByStatusStrategy;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<Project> searchByName(String name) {

        ProjectSearchStrategy strategy =
                new SearchByNameStrategy(repository);

        return strategy.search(name);
    }

    public List<Project> searchByStatus(String status) {

        ProjectSearchStrategy strategy =
                new SearchByStatusStrategy(repository);

        return strategy.search(status);
    }
}