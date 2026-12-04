package pt.fcul.pes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** Testes unitários com um relógio fixo: o resultado não depende do dia em que correm (guião 5). */
class TaskListTest {

    private static final Clock DEC_4 = Clock.fixed(Instant.parse("2026-12-04T10:00:00Z"), ZoneOffset.UTC);
    private static final LocalDate TODAY = LocalDate.of(2026, 12, 4);

    @Test
    void findsTaskIgnoringCase() {
        // Arrange
        TaskList tasks = new TaskList(DEC_4);
        Task task = new Task("Entregar projeto", TODAY);
        tasks.add(task);

        // Act
        Task found = tasks.find("entregar PROJETO");

        // Assert
        assertEquals(task, found);
    }

    @Test
    void returnsNullWhenTaskDoesNotExist() {
        assertNull(new TaskList(DEC_4).find("nada"));
    }

    @Test
    void defaultsPriorityToMedia() {
        assertEquals(Priority.MEDIA, new Task("Rever PR", TODAY).priority());
    }

    @Test
    void keepsExplicitPriority() {
        assertEquals(Priority.ALTA, new Task("Entregar", TODAY, Priority.ALTA).priority());
    }

    @Test
    void ordersTasksFromHighestToLowestPriority() {
        TaskList tasks = new TaskList(DEC_4);
        Task low = new Task("Baixa", TODAY, Priority.BAIXA);
        Task high = new Task("Alta", TODAY, Priority.ALTA);
        Task medium = new Task("Média", TODAY, Priority.MEDIA);
        tasks.add(low);
        tasks.add(high);
        tasks.add(medium);

        assertEquals(List.of(high, medium, low), tasks.byPriority());
    }

    @Test
    void preservesInsertionOrderForEqualPriorities() {
        TaskList tasks = new TaskList(DEC_4);
        Task first = new Task("Primeira", TODAY, Priority.ALTA);
        Task second = new Task("Segunda", TODAY, Priority.ALTA);
        tasks.add(first);
        tasks.add(second);

        assertEquals(List.of(first, second), tasks.byPriority());
    }

    @Test
    @Disabled("so para provar que o CI bloqueia")
    void returnsEmptyListWhenThereAreNoTasks() {
        assertEquals(List.of(), new TaskList(DEC_4).byPriority());
    }

    @Test
    void rejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class, () -> new Task("   ", TODAY));
    }

    @Test
    void listsOnlyOverdueTasks() {
        TaskList tasks = new TaskList(DEC_4);
        Task late = new Task("Atrasada", TODAY.minusDays(1));
        tasks.add(late);
        tasks.add(new Task("Hoje", TODAY));

        assertEquals(List.of(late), tasks.overdue());
    }

    @Test
    void describesDueTodayAndFuture() {
        TaskList tasks = new TaskList(DEC_4);
        tasks.add(new Task("Rever PR", TODAY));
        tasks.add(new Task("Entregar", TODAY.plusDays(2)));

        assertEquals("Rever PR: termina hoje", tasks.describe("Rever PR"));
        assertEquals("Entregar: termina em 2 dia(s)", tasks.describe("Entregar"));
    }

    @Test
    void describesOverdueTaskAcrossNewYear() {
        TaskList tasks = new TaskList(Clock.fixed(Instant.parse("2027-01-01T09:00:00Z"), ZoneOffset.UTC));
        tasks.add(new Task("Relatório", LocalDate.of(2026, 12, 31)));

        assertEquals("Relatório: atrasada 1 dia(s)", tasks.describe("Relatório"));
    }

    @Test
    void describesMissingTask() {
        assertEquals("Tarefa inexistente: Fantasma", new TaskList(DEC_4).describe("Fantasma"));
    }
}
