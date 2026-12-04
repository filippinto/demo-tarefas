package pt.fcul.pes;

import java.time.LocalDate;
import java.util.Objects;

/** Uma tarefa com título, data limite e prioridade. */
public record Task(String title, LocalDate dueDate, Priority priority) {

    /** Valida os campos: título não vazio, data obrigatória e prioridade obrigatória. */
    public Task {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(dueDate, "dueDate");
        Objects.requireNonNull(priority, "priority");
        if (title.isBlank()) {
            throw new IllegalArgumentException("O título não pode estar vazio");
        }
    }

    /** Cria uma tarefa com prioridade {@link Priority#MEDIA} por omissão. */
    public Task(String title, LocalDate dueDate) {
        this(title, dueDate, Priority.MEDIA);
    }
}
