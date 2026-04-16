package com.shruti.service;

import com.shruti.entity.Book;
import com.shruti.entity.BookDetail;
import com.shruti.repository.BookDetailRepository;
import com.shruti.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookDetailRepository bookDetailRepository;

    @Tool(description = "Check if the book recommendation service is healthy and running")
    public String healthCheck() {
        logger.debug("Inside healthCheck.....");
        return "Book MCP Server is up and running!";
    }

    @Tool(description = "Search books by title or partial title name")
    public List<Book> searchBooksByTitle(String title) {
        logger.debug("Inside searchBooksByTitle.....");
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    @Tool(description = "Search books by author name or partial author name")
    public List<Book> searchBooksByAuthor(String author) {
        logger.debug("Inside searchBooksByAuthor.....");
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    @Tool(description = "Get all books by genre such as Thriller, Fantasy, Technology, Self Help, Fiction, Non Fiction, Classic")
    public List<Book> getBooksByGenre(String genre) {
        logger.debug("Inside getBooksByGenre.....");
        return bookRepository.findByGenreIgnoreCase(genre);
    }

    @Tool(description = "Get all available book genres in the system")
    public List<String> getAllGenres() {
        logger.debug("Inside getAllGenres.....");
        return bookRepository.findDistinctGenres();
    }

    @Tool(description = "Find short books under a given number of pages, good for quick reads")
    public List<Book> findShortBooks(Integer maxPages) {
        logger.debug("Inside findShortBooks.....");
        return bookRepository.findShortBooks(maxPages);
    }

    @Tool(description = "Find highly rated books with rating equal to or above a minimum rating out of 5")
    public List<Book> findHighlyRatedBooks(Double minRating) {
        logger.debug("Inside findHighlyRatedBooks.....");
        return bookRepository.findHighlyRatedBooks(minRating);
    }

    @Tool(description = "Find books published after a given year")
    public List<Book> findRecentBooks(Integer year) {
        logger.debug("Inside findRecentBooks.....");
        return bookRepository.findBooksPublishedAfter(year);
    }

    @Tool(description = "Find books by language such as English, Spanish, French")
    public List<Book> findBooksByLanguage(String language) {
        logger.debug("Inside findBooksByLanguage.....");
        return bookRepository.findByLanguageIgnoreCase(language);
    }

    @Tool(description = "Get all books in the system")
    public List<Book> getAllBooks() {
        logger.debug("Inside getAllBooks.....");
        return bookRepository.findAll();
    }

    @Tool(description = "Find beginner friendly books suitable for first time readers on a topic")
    public List<BookDetail> findBeginnerBooks() {
        logger.debug("Inside findBeginnerBooks.....");
        return bookDetailRepository.findByDifficultyIgnoreCase("Beginner");
    }

    @Tool(description = "Find intermediate level books for readers with some prior knowledge")
    public List<BookDetail> findIntermediateBooks() {
        logger.debug("Inside findIntermediateBooks.....");
        return bookDetailRepository.findByDifficultyIgnoreCase("Intermediate");
    }

    @Tool(description = "Find books by topic or subject area such as Python, History, Mystery, Habits, Magic")
    public List<BookDetail> findBooksByTopic(String topic) {
        logger.debug("Inside findBooksByTopic.....");
        return bookDetailRepository.findByTopicContaining(topic);
    }

    @Tool(description = "Find award winning books that have received literary prizes or recognition")
    public List<BookDetail> findAwardWinningBooks() {
        logger.debug("Inside findAwardWinningBooks.....");
        return bookDetailRepository.findAwardWinningBooks();
    }

    @Tool(description = "Find books by target audience such as Beginners, General Readers, Young Adults, Adult Readers, Software Developers")
    public List<BookDetail> findBooksByAudience(String audience) {
        logger.debug("Inside findBooksByAudience.....");
        return bookDetailRepository.findByTargetAudience(audience);
    }
}
