package mk.ukim.finki.wp.emtlab1.repository;

import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}