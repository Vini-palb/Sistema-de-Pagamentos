package com.techvision.dto;

public class ProjectDTO {

    private String name;
    private String status;

    public ProjectDTO(String name, String status) {
        this.name = name;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}