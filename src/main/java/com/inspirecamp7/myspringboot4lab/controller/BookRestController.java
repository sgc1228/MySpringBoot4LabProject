package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.exception.BusinessException;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    private final BookRepository bookRepository;

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        Book savedBook = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/isbn/{isbn}/")
    public Book getBookByIsbn(@PathVariable String isbn) {
        return getOrElseThrow(bookRepository.findByIsbn(isbn));
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetail) {
        Book book = getOrElseThrow(bookRepository.findById(id));
        book.setTitle(bookDetail.getTitle());
        book.setAuthor(bookDetail.getAuthor());
        book.setIsbn(bookDetail.getIsbn());
        book.setPrice(bookDetail.getPrice());
        book.setPublishDate(bookDetail.getPublishDate());
        return bookRepository.save(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        Book book = getOrElseThrow(bookRepository.findById(id));
        bookRepository.delete(book);
        return ResponseEntity.ok("Id = " + id + " Book이 삭제 되었습니다.");
    }

    private static Book getOrElseThrow(Optional<Book> optionalBook) {
        return optionalBook.orElseThrow(
                () -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));
    }
}
