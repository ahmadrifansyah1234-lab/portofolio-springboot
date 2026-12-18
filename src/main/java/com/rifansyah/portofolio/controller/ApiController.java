package com.rifansyah.portofolio.controller;

import com.rifansyah.portofolio.model.ContactMessage;
import com.rifansyah.portofolio.model.Profile;
import com.rifansyah.portofolio.model.Project;
import com.rifansyah.portofolio.model.Skill;
import com.rifansyah.portofolio.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService service;

    public ApiController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public Profile profile() {
        return service.getProfile();
    }

    @GetMapping("/skills")
    public List<Skill> skills() {
        return service.getSkills();
    }

    @GetMapping("/projects")
    public List<Project> projects() {
        return service.getAllProjects();
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> projectDetail(@PathVariable Long id) {
        return service.getProjectById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addProject(project));
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> updateProject(@PathVariable Long id, @Valid @RequestBody Project project) {
        return service.updateProject(id, project)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> notFound(id));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable Long id) {
        if (service.deleteProject(id)) {
            return ResponseEntity.noContent().build();
        }
        return notFound(id);
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> sendContact(@Valid @RequestBody ContactMessage message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveMessage(message));
    }

    private ResponseEntity<Map<String, Object>> notFound(Long id) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", 404);
        body.put("error", "Not Found");
        body.put("message", "Proyek dengan id " + id + " tidak ditemukan");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
