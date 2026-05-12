package mk.ukim.finki.wp.emtlab1.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.emtlab1.model.exception.BookNotFoundException;
import mk.ukim.finki.wp.emtlab1.service.domain.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<DisplayBookDto>> findAll() {
        return ResponseEntity.ok(
                bookService.findAll().stream()
                        .map(DisplayBookDto::from)
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayBookDto> findById(@PathVariable Long id) {
        return bookService.findById(id)
                .map(DisplayBookDto::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayBookDto> save(@RequestBody @Valid CreateBookDto bookDto) {
        return bookService.create(bookDto)
                .map(DisplayBookDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<DisplayBookDto> update(@PathVariable Long id,
                                                 @RequestBody @Valid CreateBookDto bookDto) {
        return bookService.update(id, bookDto)
                .map(DisplayBookDto::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/rent")
    public ResponseEntity<DisplayBookDto> rent(@PathVariable Long id) {
        return bookService.rent(id)
                .map(DisplayBookDto::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}
