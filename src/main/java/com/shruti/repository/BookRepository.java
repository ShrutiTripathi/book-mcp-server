package com.shruti.repository;

import com.shruti.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Book> findByTitleContainingIgnoreCase(@Param("title") String title);

    @Query("SELECT b FROM Book b WHERE LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))")
    List<Book> findByAuthorContainingIgnoreCase(@Param("author") String author);

    @Query("SELECT b FROM Book b WHERE UPPER(b.genre) = UPPER(:genre)")
    List<Book> findByGenreIgnoreCase(@Param("genre") String genre);

    @Query("SELECT DISTINCT b.genre FROM Book b ORDER BY b.genre")
    List<String> findDistinctGenres();

    @Query("SELECT b FROM Book b WHERE b.pages <= :maxPages ORDER BY b.pages ASC")
    List<Book> findShortBooks(@Param("maxPages") Integer maxPages);

    @Query("SELECT b FROM Book b WHERE b.rating >= :minRating ORDER BY b.rating DESC")
    List<Book> findHighlyRatedBooks(@Param("minRating") Double minRating);

    @Query("SELECT b FROM Book b WHERE b.publishedYear >= :year ORDER BY b.publishedYear DESC")
    List<Book> findBooksPublishedAfter(@Param("year") Integer year);

    @Query("SELECT b FROM Book b WHERE UPPER(b.language) = UPPER(:language)")
    List<Book> findByLanguageIgnoreCase(@Param("language") String language);
}
