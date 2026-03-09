package com.techvision.strategy;

import com.techvision.model.Project;
import java.util.List;

public interface ProjectSearchStrategy {

    List<Project> search(String value);
}