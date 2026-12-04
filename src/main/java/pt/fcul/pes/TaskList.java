package pt.fcul.pes;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * Lista de tarefas com prazos.
 *
 * <p>O dia de hoje vem de um {@link Clock} injetado: em produção usa-se o relógio do sistema,
 * nos testes um relógio fixo, o que torna os testes determinísticos (guião 5).
 */
public final class TaskList {

    private final List<Task> tasks = new ArrayList<>();
    private final Clock clock;

    /** Cria uma lista vazia que usa este relógio para saber o dia de hoje. */
    public TaskList(Clock clock) {
        this.clock = clock;
    }

    /** Acrescenta uma tarefa. */
    public void add(Task task) {
        tasks.add(task);
    }

    /** Procura pelo título, ignorando maiúsculas; devolve {@code null} se não existir. */
    public @Nullable Task find(String title) {
        for (Task task : tasks) {
            if (task.title().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;
    }

    /** Tarefas ordenadas da prioridade mais alta para a mais baixa, preservando a ordem em caso de empate. */
    public List<Task> byPriority() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::priority).reversed())
                .toList();
    }

    /** Tarefas cuja data limite já passou. */
    public List<Task> overdue() {
        LocalDate today = LocalDate.now(clock);
        return tasks.stream().filter(task -> task.dueDate().isBefore(today)).toList();
    }

    /** Descreve o prazo da tarefa com este título. */
    public String describe(String title) {
        Task task = find(title);
        if (task == null) {
            return "Tarefa inexistente: " + title;
        }
        long days = ChronoUnit.DAYS.between(LocalDate.now(clock), task.dueDate());
        if (days == 0) {
            return task.title() + ": termina hoje";
        }
        if (days > 0) {
            return task.title() + ": termina em " + days + " dia(s)";
        }
        long daysLate = -days;
        return task.title() + ": atrasada " + daysLate + " dia(s)";
    }
}
