package com.example.application.repository;

import com.example.application.model.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionRecord, Long> {
    List<TransactionRecord> findByUserId(Long userId);
    List<TransactionRecord> findByBookId(Long bookId);
    List<TransactionRecord> findByUserIdAndType(Long userId, TransactionRecord.TransactionType type);
}