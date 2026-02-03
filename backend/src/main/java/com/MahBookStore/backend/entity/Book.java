// package com.MahBookStore.backend.entity;

// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Table(name = "books")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// public class Book {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(nullable = false)
//     private String title;

//     @Column(nullable = false)
//     private String author;

//     @Column(nullable = false)
//     private Double price;

//     private String genre;

//     private Integer ageLimit;

//     // Image URL for frontend display
//     private String imageUrl;

//     @ManyToOne(fetch = FetchType.LAZY)
//     @JoinColumn(name = "category_id")
//     private Category category;

//     // ✅ Custom constructor used by DataSeeder
//     public Book(
//             Long id,
//             String title,
//             String author,
//             Double price,
//             String genre,
//             Integer ageLimit,
//             String imageUrl,
//             Category category
//     ) {
//         this.id = id;
//         this.title = title;
//         this.author = author;
//         this.price = price;
//         this.genre = genre;
//         this.ageLimit = ageLimit;
//         this.imageUrl = imageUrl;
//         this.category = category;
//     }
// }



package com.MahBookStore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private Double price;
    private String genre;
    private Integer ageLimit; 

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Book(Long id, String title, String author, double price,
            String imageUrl, Category category) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.price = price;
    this.imageUrl = imageUrl;
   
    this.category = category;
}

}
