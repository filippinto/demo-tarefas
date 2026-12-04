package pt.fcul.pes;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;

/** Ponto de entrada: cria algumas tarefas e mostra os prazos. */
public final class App {

    private App() {
    }

    /** Executa a aplicação de exemplo. */
    public static void main(String[] args) {
        Clock clock = Clock.system(ZoneId.systemDefault());
        LocalDate today = LocalDate.now(clock);

        TaskList tasks = new TaskList(clock);
        tasks.add(new Task("Entregar projeto", today.plusDays(2)));
        tasks.add(new Task("Rever PR", today));
        tasks.add(new Task("Responder a issue", today.minusDays(1)));

        String[] titles = {"Entregar projeto", "Rever PR", "Responder a issue", "Inexistente"};
        for (String title : titles) {
            System.out.println(tasks.describe(title));
        }
        System.out.println("Atrasadas: " + tasks.overdue().size());
    }
}
