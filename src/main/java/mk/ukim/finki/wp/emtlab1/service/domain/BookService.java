package mk.ukim.finki.wp.emtlab1.service.domain;

import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Optional<Book> create(CreateBookDto bookDto);
    Optional<Book> update(Long id, CreateBookDto bookDto);
    void deleteById(Long id);
    Optional<Book> rent(Long id);
}