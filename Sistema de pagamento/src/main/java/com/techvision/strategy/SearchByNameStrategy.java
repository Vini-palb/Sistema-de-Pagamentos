package com.techvision.strategy;

import com.techvision.model.Project;
import com.techvision.repository.ProjectRepository;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByNameStrategy implements ProjectSearchStrategy {

    private ProjectRepository repository;

    public SearchByNameStrategy(ProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Project> search(String name) {

        return repository.findAll()
                .stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
}