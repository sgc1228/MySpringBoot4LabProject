package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class BookRepositoryTest {
    @Autowired
    BookRepository bookRepository;

    @Test
    void testCreateBook() {
        Book book = Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build();

        Book addedBook = bookRepository.save(book);

        assertThat(addedBook).isNotNull();
        assertThat(addedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(addedBook.getIsbn()).isEqualTo("9788956746425");
    }

    @Test
    void testFindByIsbn() {
        bookRepository.save(Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build());

        Book book = bookRepository.findByIsbn("9788956746432")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        assertThat(book.getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(book.getAuthor()).isEqualTo("박둘리");
    }

    @Test
    void testFindByAuthor() {
        bookRepository.save(Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build());
        bookRepository.save(Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build());

        List<Book> books = bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("스프링 부트 입문");
    }

    @Test
    void testUpdateBook() {
        bookRepository.save(Book.builder()
                .title("스프링 부트 입문")
                .author("홍길동")
                .isbn("9788956746425")
                .price(30000)
                .publishDate(LocalDate.of(2025, 5, 7))
                .build());

        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        book.setPrice(32000);

        Book updatedBook = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        assertThat(updatedBook.getPrice()).isEqualTo(32000);
    }

    @Test
    void testDeleteBook() {
        bookRepository.save(Book.builder()
                .title("JPA 프로그래밍")
                .author("박둘리")
                .isbn("9788956746432")
                .price(35000)
                .publishDate(LocalDate.of(2025, 4, 30))
                .build());

        Book book = bookRepository.findByIsbn("9788956746432")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        bookRepository.delete(book);

        assertThat(bookRepository.findByIsbn("9788956746432")).isEmpty();
    }
}
