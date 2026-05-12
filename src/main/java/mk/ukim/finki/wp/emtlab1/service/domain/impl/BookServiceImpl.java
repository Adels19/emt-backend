package mk.ukim.finki.wp.emtlab1.service.domain.impl;


import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.exception.BookNotAvailableException;
import mk.ukim.finki.wp.emtlab1.repository.AuthorRepository;
import mk.ukim.finki.wp.emtlab1.repository.BookRepository;
import mk.ukim.finki.wp.emtlab1.service.domain.BookService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Optional<Book> create(CreateBookDto bookDto) {
        return authorRepository.findById(bookDto.authorId())
                .map(author -> {
                    Book book = new Book();
                    book.setName(bookDto.name());
                    book.setCategory(bookDto.category());
                    book.setAuthor(author);
                    book.setState(bookDto.state());
                    book.setAvailableCopies(bookDto.availableCopies());
                    return bookRepository.save(book);
                });
    }

    @Override
    public Optional<Book> update(Long id, CreateBookDto bookDto) {
        return bookRepository.findById(id)
                .flatMap(book -> authorRepository.findById(bookDto.authorId())
                        .map(author -> {
                            book.setName(bookDto.name());
                            book.setCategory(bookDto.category());
                            book.setAuthor(author);
                            book.setState(bookDto.state());
                            book.setAvailableCopies(bookDto.availableCopies());
                            return bookRepository.save(book);
                        }));
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Optional<Book>rent(Long id) {
        return bookRepository.findById(id)
                .map(book -> {
                    if (book.getState() == BookState.BAD || book.getAvailableCopies() <= 0) {
                        throw new BookNotAvailableException(id);
                    }
                    book.setAvailableCopies(book.getAvailableCopies() - 1);
                    book.setUpdatedAt(LocalDateTime.now());
                    return bookRepository.save(book);
                });
    }
}