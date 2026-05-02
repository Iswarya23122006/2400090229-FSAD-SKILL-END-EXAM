package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Project Entity Class - Mapped to 'project' table in fsadendexam database.
 * Package: com.klef.fsad.exam
 */
@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private int id;

    @Column(name = "project_name", nullable = false, length = 100)
    private String name;

    @Column(name = "project_description", length = 500)
    private String description;

    @Column(name = "project_date")
    private LocalDate date;

    @Column(name = "project_status", length = 50)
    private String status;

    @Column(name = "project_budget")
    private double budget;

    @Column(name = "project_manager", length = 100)
    private String projectManager;

    @Column(name = "project_team_size")
    private int teamSize;

    // ===== Constructors =====

    public Project() {
    }

    public Project(String name, String description, LocalDate date,
                   String status, double budget, String projectManager, int teamSize) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.budget = budget;
        this.projectManager = projectManager;
        this.teamSize = teamSize;
    }

    // ===== Getters and Setters =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getProjectManager() {
        return projectManager;
    }

    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    // ===== toString =====

    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", budget=" + budget +
                ", projectManager='" + projectManager + '\'' +
                ", teamSize=" + teamSize +
                '}';
    }
}
