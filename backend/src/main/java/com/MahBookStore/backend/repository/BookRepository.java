
package com.MahBookStore.backend.repository;
import com.MahBookStore.backend.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByPriceBetween(Double min, Double max);
}
