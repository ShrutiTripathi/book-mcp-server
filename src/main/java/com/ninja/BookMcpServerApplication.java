package com.ninja;

import com.ninja.service.BookService;
import com.ninja.service.ReadingListService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookMcpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookMcpServerApplication.class, args);
    }

    @Bean
    public ToolCallbackProvider bookTools(BookService bookService, ReadingListService readingListService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(bookService, readingListService)
                .build();
    }
}
