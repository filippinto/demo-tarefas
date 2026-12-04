package pt.fcul.pes;

import java.time.LocalDate;
import java.util.Objects;

/** Uma tarefa com título e data limite. */
public record Task(String title, LocalDate dueDate) {

    /** Valida os campos: título não vazio e data obrigatória. */
    public Task {
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(dueDate, "dueDate");
        if (title.isBlank()) {
            throw new IllegalArgumentException("O título não pode estar vazio");
        }
    }
}
