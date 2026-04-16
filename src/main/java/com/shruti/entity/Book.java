package com.shruti.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "author")
    private String author;

    @Column(name = "genre")
    private String genre;

    @Column(name = "pages")
    private Integer pages;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "language")
    private String language;

    @Column(name = "published_year")
    private Integer publishedYear;

    @Column(name = "isbn")
    private String isbn;
}
