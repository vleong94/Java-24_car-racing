package controller;

import model.Carrera;
import model.Coche;
import java.util.List;
import java.util.Random;

public class CarreraController {

    private static final Random random = new Random();
    private static final double AVANCE_MIN = 20.0;
    private static final double AVANCE_MAX = 50.0;

    public void simular(Carrera carrera) {
        System.out.printf("\n>>> INICIANDO CARRERA %d (%.2f km) <<<%n", 
                carrera.getIdCarrera(), carrera.getDistanciaMeta());

        carrera.prepararParrilla();

        int vueltas = 0;
        while (!carrera.verificarEstadoTerminacion()) {
            vueltas++;
            avanzarTurno(carrera.getParticipantes());
        }

        System.out.println(">>> Carrera finalizada en " + vueltas + " vueltas.");
        resolverResultados(carrera.getParticipantes());
    }

    private void avanzarTurno(List<Coche> coches) {
        for (Coche coche : coches) {
            coche.avanzar(AVANCE_MIN + (random.nextDouble() * (AVANCE_MAX - AVANCE_MIN)));
        }
    }

    private void resolverResultados(List<Coche> parrilla) {
        parrilla.sort(null);

        System.out.println("\n=== RESULTADOS DE LA CARRERA ===");
        System.out.printf("%-5s %-25s %-10s %-10s%n", "Pos", "Coche", "Dorsal", "Puntos");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < parrilla.size(); i++) {
            Coche c = parrilla.get(i);
            int puntos = 0;

            if (i == 0) puntos = 10;
            else if (i == 1) puntos = 8;
            else if (i == 2) puntos = 6;

            c.sumarPuntos(puntos);

            System.out.printf("%-5d %-25s %-10s +%-9d%n",
                    (i + 1), c.getMarca() + " " + c.getModelo(), c.getDorsal(), puntos);
        }
        System.out.println("-------------------------------------------------------");
    }
}