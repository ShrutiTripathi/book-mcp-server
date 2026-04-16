package com.shruti.service;

import com.shruti.entity.ReadingList;
import com.shruti.repository.ReadingListRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReadingListService {

    private static final Logger logger = LoggerFactory.getLogger(ReadingListService.class);

    @Autowired
    private ReadingListRepository readingListRepository;

    @Tool(description = "Get all must read books that are highly recommended and essential reading")
    public List<ReadingList> getMustReadBooks() {
        logger.debug("Inside getMustReadBooks.....");
        return readingListRepository.findMustReadBooks();
    }

    @Tool(description = "Get all recommended books that are good reads worth picking up")
    public List<ReadingList> getRecommendedBooks() {
        logger.debug("Inside getRecommendedBooks.....");
        return readingListRepository.findRecommendedBooks();
    }

    @Tool(description = "Get optional books that are nice to read if you have time")
    public List<ReadingList> getOptionalBooks() {
        logger.debug("Inside getOptionalBooks.....");
        return readingListRepository.findOptionalBooks();
    }

    @Tool(description = "Get reading list books by category such as Technology, Self Help, Fiction, Non Fiction, Fantasy, Thriller, Classic")
    public List<ReadingList> getReadingListByCategory(String category) {
        logger.debug("Inside getReadingListByCategory.....");
        return readingListRepository.findByCategoryIgnoreCase(category);
    }

    @Tool(description = "Get all reading list categories available")
    public List<String> getReadingListCategories() {
        logger.debug("Inside getReadingListCategories.....");
        return readingListRepository.findDistinctCategories();
    }

    @Tool(description = "Get all suggested books including must read and recommended books combined")
    public List<ReadingList> getAllSuggestedBooks() {
        logger.debug("Inside getAllSuggestedBooks.....");
        return readingListRepository.findSuggestedBooks();
    }
}
