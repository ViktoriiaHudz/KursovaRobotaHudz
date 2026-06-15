package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/projects/count")
    public ResponseEntity<String> projectsCount() {
        return ResponseEntity.ok("GET /analytics/projects/count OK");
    }

    @GetMapping("/tasks/count")
    public ResponseEntity<String> tasksCount() {
        return ResponseEntity.ok("GET /analytics/tasks/count OK");
    }

    @GetMapping("/tasks/active")
    public ResponseEntity<String> activeTasks() {
        return ResponseEntity.ok("GET /analytics/tasks/active OK");
    }

    @GetMapping("/tasks/completed")
    public ResponseEntity<String> completedTasks() {
        return ResponseEntity.ok("GET /analytics/tasks/completed OK");
    }

    @GetMapping("/tasks/by-priority")
    public ResponseEntity<String> tasksByPriority() {
        return ResponseEntity.ok("GET /analytics/tasks/by-priority OK");
    }
}