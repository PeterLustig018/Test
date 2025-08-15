package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class BookRepositoryTests {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void saveAndFindBook() {
        Book book = new Book("Test Book");
        Book saved = bookRepository.save(book);
        assertThat(saved.getId()).isNotNull();
        assertThat(bookRepository.findAll()).hasSize(1)
            .first().extracting(Book::getTitle).isEqualTo("Test Book");
    }
}
