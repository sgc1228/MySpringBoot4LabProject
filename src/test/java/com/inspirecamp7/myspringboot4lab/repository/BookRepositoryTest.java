package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        book1 = Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();

        book2 = Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build();
    }

    @Test
    void testCreateBook() {
        Book savedBook = bookRepository.save(book1);

        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(savedBook.getAuthor()).isEqualTo("홍길동");
        assertThat(savedBook.getIsbn()).isEqualTo("9788956746425");
        assertThat(savedBook.getPrice()).isEqualTo(30000);
        assertThat(savedBook.getPublishDate()).isEqualTo(LocalDate.of(2025, 5, 7));
    }

    @Test
    void testFindByIsbn() {
        bookRepository.save(book1);
        bookRepository.save(book2);

        Optional<Book> foundBook = bookRepository.findByIsbn("9788956746432");

        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(bookRepository.findByIsbn("9999999999999")).isEmpty();
    }

    @Test
    void testFindByAuthor() {
        bookRepository.save(book1);
        bookRepository.save(book2);

        List<Book> books = bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getIsbn()).isEqualTo("9788956746425");
    }

    @Test
    void testUpdateBook() {
        Book savedBook = bookRepository.save(book1);

        savedBook.setPrice(32000);
        savedBook.setTitle("스프링 부트 입문 개정판");
        bookRepository.saveAndFlush(savedBook);

        Book updatedBook = bookRepository.findById(savedBook.getId()).orElseThrow();
        assertThat(updatedBook.getPrice()).isEqualTo(32000);
        assertThat(updatedBook.getTitle()).isEqualTo("스프링 부트 입문 개정판");
    }

    @Test
    void testDeleteBook() {
        Book savedBook = bookRepository.save(book2);
        Long id = savedBook.getId();

        bookRepository.delete(savedBook);
        bookRepository.flush();

        assertThat(bookRepository.findById(id)).isEmpty();
    }
}
