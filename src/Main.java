import java.util.Scanner;

import service.AgendaService;
import console.AgendaConsolaApp;

public class Main {
    public static void main(String[] args) {
        AgendaService agendaService = new AgendaService();
        AgendaConsolaApp app = new AgendaConsolaApp(agendaService, new Scanner(System.in));
        app.iniciar();
    }
}
