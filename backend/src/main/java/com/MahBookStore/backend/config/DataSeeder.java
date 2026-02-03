package com.MahBookStore.backend.config;

import com.MahBookStore.backend.entity.Book;
import com.MahBookStore.backend.entity.Category;
import com.MahBookStore.backend.repository.BookRepository;
import com.MahBookStore.backend.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;    

import java.util.Arrays;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(BookRepository bookRepo,
                                   CategoryRepository categoryRepo) {

        return args -> {

            // 1️⃣ Create Categories (only once)
            if (categoryRepo.count() == 0) {

                Category fiction = new Category(null, "Fiction", null);
                Category technology = new Category(null, "Technology", null);
                Category science = new Category(null, "Science", null);

                categoryRepo.saveAll(Arrays.asList(fiction, technology, science));

                // 2️⃣ Add Books
                bookRepo.saveAll(Arrays.asList(

                    new Book(
                        null,
                        "The Great Gatsby",
                        "F. Scott Fitzgerald",
                        15.99,
                        "Classic",
                        16,
                        "gatsby.jpg",
                        fiction
                    ),

                    new Book(
                        null,
                        "Clean Code",
                        "Robert C. Martin",
                        45.00,
                        "Programming",
                        18,
                        "cleancode.jpg",
                        technology
                    ),

                    new Book(
                        null,
                        "Brief Answers to the Big Questions",
                        "Stephen Hawking",
                        30.00,
                        "Science",
                        14,
                        "hawking.jpg",
                        science
                    ),

                    new Book(
                        null,
                        "Spring Boot in Action",
                        "Craig Walls",
                        39.99,
                        "Programming",
                        18,
                        "springboot.jpg",
                        technology
                    )
                ));

                System.out.println("✅ Database Seeded with Initial Categories & Books");
            } else {
                System.out.println("ℹ️ Database already seeded. Skipping.");
            }
        };
    }
}
