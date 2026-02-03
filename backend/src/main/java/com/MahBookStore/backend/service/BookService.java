package com.MahBookStore.backend.service;



import com.MahBookStore.backend.dto.BookDTO;
import java.util.List;

public interface BookService {
    BookDTO createBook(BookDTO bookDTO);
    List<BookDTO> getAllBooks();
    BookDTO getBookById(Long id);
    List<BookDTO> getBooksByPriceRange(Double min, Double max);
}
