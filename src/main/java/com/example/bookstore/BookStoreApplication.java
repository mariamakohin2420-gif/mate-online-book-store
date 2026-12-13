package com.example.bookstore;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookStoreApplication {
    public static void main(String[] args) {

        SpringApplication.run(BookStoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(BookService bookService) {
        return args -> {
            Book book = new Book();
            book.setTitle("Clean Code");
            book.setAuthor("Robert C. Martin");
            book.setIsbn("978-0132350884");
            book.setPrice(BigDecimal.valueOf(45.99));
            book.setDescription("A handBook of agile software craftsmanship");
            book.setCoverImage("clean-code.jpg");

            Book saveBook = bookService.save(book);
            System.out.println("Saved book: " + saveBook);
            System.out.println("All books: " + bookService.findAll());
        };
    }

}
