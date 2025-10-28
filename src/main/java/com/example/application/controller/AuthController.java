package com.example.application.controller;

import com.example.application.model.Usuario;
import com.example.application.model.TransactionRecord;
import com.example.application.service.BookService;
import com.example.application.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private BookService bookService;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials, HttpSession session) {
        try {
            Usuario user = usuarioService.authenticateUser(
                credentials.get("email"),
                credentials.get("password")
            );
            // Store user data in HTTP session
            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getNombre());
            session.setAttribute("userEmail", user.getEmail());
            
            return ResponseEntity.ok(Map.of(
                "userId", user.getId(),
                "nombre", user.getNombre(),
                "email", user.getEmail()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody Usuario user) {
        try {
            Usuario newUser = usuarioService.registerUser(user);
            return ResponseEntity.ok(Map.of(
                "userId", newUser.getId(),
                "nombre", newUser.getNombre(),
                "email", newUser.getEmail()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/user/{userId}/transactions")
    public ResponseEntity<List<TransactionRecord>> getUserTransactions(@PathVariable Long userId) {
        // For now, return empty list until transaction tracking is fully implemented
        return ResponseEntity.ok(Collections.emptyList());
    }

    @GetMapping("/user/{userId}/rentals")
    public ResponseEntity<List<TransactionRecord>> getUserRentals(@PathVariable Long userId) {
        // For now, return empty list until transaction tracking is fully implemented
        return ResponseEntity.ok(Collections.emptyList());
    }

    @GetMapping("/user/{userId}/purchases")
    public ResponseEntity<List<TransactionRecord>> getUserPurchases(@PathVariable Long userId) {
        // For now, return empty list until transaction tracking is fully implemented
        return ResponseEntity.ok(Collections.emptyList());
    }
}