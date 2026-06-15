package ua.opnu.labwork2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/tasks")
    public ResponseEntity<String> searchTasks(
            @RequestParam String query) {

        return ResponseEntity.ok("GET /search/tasks OK");
    }

    @GetMapping("/tasks/advanced")
    public ResponseEntity<String> advancedSearch(
            @RequestParam String query,
            @RequestParam String status,
            @RequestParam String priority) {

        return ResponseEntity.ok("GET /search/tasks/advanced OK");
    }

    @GetMapping("/users")
    public ResponseEntity<String> searchUsers(
            @RequestParam String query) {

        return ResponseEntity.ok("GET /search/users OK");
    }
}