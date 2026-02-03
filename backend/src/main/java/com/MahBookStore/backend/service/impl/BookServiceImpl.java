package com.MahBookStore.backend.service.impl;

// import com.app.dto.BookDTO;
// import com.app.entity.Book;
// import com.app.entity.Category;
// import com.app.exception.ResourceNotFoundException; // Custom exception
// import com.app.repository.BookRepository;
// import com.app.repository.CategoryRepository;
// import com.app.service.BookService;
import com.MahBookStore.backend.dto.BookDTO;
import com.MahBookStore.backend.entity.Book;
import com.MahBookStore.backend.entity.Category;
import com.MahBookStore.backend.repository.BookRepository;
import com.MahBookStore.backend.repository.CategoryRepository;
import com.MahBookStore.backend.service.BookService;
// import com.MahBookStore.backend.exception.ResourceNotFoundException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private static final Logger logger = LogManager.getLogger(BookServiceImpl.class);

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public BookDTO createBook(BookDTO dto) {
        logger.info("Creating a new book: {}", dto.getTitle());
        
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        
        // Find category or throw exception
        Category category = categoryRepository.findByName(dto.getCategoryName())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        book.setCategory(category);

        Book savedBook = bookRepository.save(book);
        dto.setId(savedBook.getId());
        return dto;
    }

    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        return mapToDTO(book);
    }

    @Override
    public List<BookDTO> getBooksByPriceRange(Double min, Double max) {
        return bookRepository.findByPriceBetween(min, max).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Helper method to convert Entity to DTO
    private BookDTO mapToDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        dto.setCategoryName(book.getCategory().getName());
        return dto;
    }
}