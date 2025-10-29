package com.example.application.controller;

import com.example.application.model.TransactionRecord;
import com.example.application.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookTransactionController {

    @Autowired
    private BookService bookService;

    @PostMapping("/{bookId}/rent")
    public ResponseEntity<?> rentBook(
            @PathVariable Long bookId,
            @RequestBody Map<String, Object> request) {
        
        Long userId = Long.valueOf(request.get("userId").toString());
        Integer days = (Integer) request.get("days");
        
        boolean success = bookService.rentBook(bookId, userId, days);
        
        if (success) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.badRequest()
                .body(Map.of("message", "No se pudo rentar el libro"));
        }
    }

    @PostMapping("/{bookId}/purchase")
    public ResponseEntity<?> purchaseBook(
            @PathVariable Long bookId,
            @RequestBody Map<String, Object> request) {
        
        Long userId = Long.valueOf(request.get("userId").toString());
        
        boolean success = bookService.sellBook(bookId, userId);
        
        if (success) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.badRequest()
                .body(Map.of("message", "No se pudo comprar el libro"));
        }
    }
}