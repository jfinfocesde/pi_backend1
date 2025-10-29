package com.example.application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.application.service.BookService;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/{id}/rent")
    public ResponseEntity<?> rentBook(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        // Extract userId and days from request
        Long userId = null;
        Object userIdObj = request.get("userId");
        if (userIdObj != null) {
            try {
                if (userIdObj instanceof Number) {
                    userId = ((Number) userIdObj).longValue();
                } else if (userIdObj instanceof String && !((String) userIdObj).isEmpty()) {
                    userId = Long.parseLong((String) userIdObj);
                }
            } catch (Exception e) {
                // Si no se puede convertir, lo dejamos en null
            }
        }
        int days = request.containsKey("days") ? ((Number) request.get("days")).intValue() : 7;

        boolean success = bookService.rentBook(id, userId, days);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "Libro rentado exitosamente"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("error", "El libro no está disponible para renta"));
        }
    }
}