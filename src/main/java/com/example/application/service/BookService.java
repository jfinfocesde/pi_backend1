package com.example.application.service;

import com.example.application.model.*;
import com.example.application.repository.BookRepository;
import com.example.application.repository.TransactionRepository;
import com.example.application.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository repository;
    private final TransactionRepository transactionRepository;
    private final UsuarioRepository usuarioRepository;

    public BookService(BookRepository repository, 
                      TransactionRepository transactionRepository,
                      UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.transactionRepository = transactionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return repository.findById(id);
    }

    public Book save(Book book) {
        return repository.save(book);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public boolean rentBook(Long id, Long userId, int days) {
        Optional<Book> bookOpt = repository.findById(id);
        Usuario user = null;
        if (userId != null) {
            user = usuarioRepository.findById(userId).orElse(null);
        }
        if (bookOpt.isPresent() && bookOpt.get().isAvailable()) {
            Book book = bookOpt.get();
            book.setAvailable(false);
            if (book instanceof RentBook) {
                ((RentBook) book).setRentalDays(days);
            }
            repository.save(book);
            TransactionRecord transaction = new TransactionRecord();
            transaction.setUser(user); // Puede ser null para renta anónima
            transaction.setBook(book);
            transaction.setType(TransactionRecord.TransactionType.RENT);
            transaction.setReturnDate(LocalDateTime.now().plusDays(days));
            transaction.setAmount(book instanceof RentBook ? ((RentBook) book).getPrice() : 0.0);
            transactionRepository.save(transaction);
            return true;
        }
        return false;
    }

    public boolean sellBook(Long id, Long userId) {
        Optional<Book> bookOpt = repository.findById(id);
        Optional<Usuario> userOpt = usuarioRepository.findById(userId);
        
        if (bookOpt.isPresent() && userOpt.isPresent() && bookOpt.get().isAvailable()) {
            Book book = bookOpt.get();
            Usuario user = userOpt.get();
            
            book.setAvailable(false);
            repository.save(book);
            
            TransactionRecord transaction = new TransactionRecord();
            transaction.setUser(user);
            transaction.setBook(book);
            transaction.setType(TransactionRecord.TransactionType.PURCHASE);
            transaction.setAmount(book.getPrice());
            transactionRepository.save(transaction);
            
            return true;
        }
        return false;
    }

    @PostConstruct
    private void init() {
        if (repository.count() == 0) {
            repository.save(new SaleBook("Java efectivo", "Joshua Bloch", 45.0, "nuevo"));
            repository.save(new RentBook("Código Limpio", "Robert C. Martin", 5.0, 7));
            repository.save(new SaleBook("Concurrencia en Java", "Brian Goetz", 50.0, "usado"));
        }
    }

}
