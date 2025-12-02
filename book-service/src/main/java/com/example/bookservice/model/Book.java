package com.example.bookservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private Double price;

    private String description;

    @Enumerated(EnumType.STRING)
    private BookState state;

    @Enumerated(EnumType.STRING)
    private BookLanguage language;

    private String photoUrl;

    private Long storeId;
}

