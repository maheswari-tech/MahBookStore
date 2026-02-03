package com.MahBookStore.backend.dto;

import lombok.Data;

@Data
public class BookDTO {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private String categoryName;
    private String imageUrl;
}
