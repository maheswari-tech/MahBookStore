package com.MahBookStore.backend.repository;

// TODO: Update the import below to match the actual package of Category class
// Example: If Category is in 'com.MahBookStore.backend.entity', use that package
import com.MahBookStore.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
 Optional<Category> findByName(String name);
}
