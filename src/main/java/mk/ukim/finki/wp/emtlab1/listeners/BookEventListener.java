package mk.ukim.finki.wp.emtlab1.listeners;

import lombok.extern.slf4j.Slf4j;
import mk.ukim.finki.wp.emtlab1.events.BookUnavailableEvent;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
public class BookEventListener {

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Async
    public void onBookUnavailable(BookUnavailableEvent event) {
        log.info("[ASYNC - thread: {}] Book '{}' is unavailable.",
                Thread.currentThread().getName(),
                event.book().getName());

        simulateProcessing(event);
    }

    private void simulateProcessing(BookUnavailableEvent event) {
        try {
            Thread.sleep(2000);
            log.info("Processed unavailable book event for '{}'.",
                    event.book().getName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}