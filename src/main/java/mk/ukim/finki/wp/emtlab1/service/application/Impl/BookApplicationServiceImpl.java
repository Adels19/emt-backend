package mk.ukim.finki.wp.emtlab1.service.application.Impl;


import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.emtlab1.model.exception.AuthorNotFoundException;
import mk.ukim.finki.wp.emtlab1.service.application.BookApplicationService;
import mk.ukim.finki.wp.emtlab1.service.domain.AuthorService;
import mk.ukim.finki.wp.emtlab1.service.domain.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final AuthorService authorService;

    @Override
    public Optional<DisplayBookDto> findById(Long id) {
        return this.bookService
                .findById(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(this.bookService.findAll());
    }

    @Override
    public DisplayBookDto create(CreateBookDto createBookDto) {
        Author author = this.authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));

        return this.bookService
                .create(createBookDto)
                .map(DisplayBookDto::from)
                .orElseThrow();
    }

    @Override
    public Optional<DisplayBookDto> update(Long id, CreateBookDto createBookDto) {
        Author author = this.authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));

        return this.bookService
                .update(id, createBookDto)
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> deleteById(Long id) {
        Optional<Book> book = this.bookService.findById(id);
        this.bookService.deleteById(id);
        return book.map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> markAsRented(Long id) {
        return this.bookService
                .rent(id)
                .map(DisplayBookDto::from);
    }
}
