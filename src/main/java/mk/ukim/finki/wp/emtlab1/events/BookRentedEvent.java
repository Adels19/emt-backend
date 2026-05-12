package mk.ukim.finki.wp.emtlab1.events;

import mk.ukim.finki.wp.emtlab1.model.domain.Book;

public record BookRentedEvent(Book book) {
}