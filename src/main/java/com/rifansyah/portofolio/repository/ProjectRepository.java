package com.rifansyah.portofolio.repository;

import com.rifansyah.portofolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
