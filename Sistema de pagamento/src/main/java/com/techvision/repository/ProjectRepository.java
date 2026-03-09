package com.techvision.repository;

import com.techvision.model.Project;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProjectRepository {

    private final List<Project> projects = new ArrayList<>();

    public ProjectRepository() {

        projects.add(new Project("Sistema de Pagamentos", "EM_DESENVOLVIMENTO"));
        projects.add(new Project("Portal Web", "EM_TESTES"));
        projects.add(new Project("App Mobile", "CONCLUIDO"));
    }

    public List<Project> findAll() {
        return projects;
    }
}