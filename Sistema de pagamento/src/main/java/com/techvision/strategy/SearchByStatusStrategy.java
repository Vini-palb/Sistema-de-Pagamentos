package com.techvision.strategy;

import com.techvision.model.Project;
import com.techvision.repository.ProjectRepository;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByStatusStrategy implements ProjectSearchStrategy {

    private ProjectRepository repository;

    public SearchByStatusStrategy(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Project> search(String status) {

        return repository.findAll()
                .stream()
                .filter(p -> p.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }
}