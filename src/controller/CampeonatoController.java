package controller;

import model.Campeonato;
import model.Carrera;
import model.Coche;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class CampeonatoController {

    private final Scanner scanner = new Scanner(System.in);
    private Campeonato campeonato;
    private final CarreraController carreraController = new CarreraController();
    private final Random random = new Random();

    public void configurar() {
        System.out.println("--- CONFIGURACIÓN DEL CAMPEONATO ---");

        int numCoches = leerEntero("Número de coches participantes: ", 2, 20);
        List<Coche> coches = new ArrayList<>();
        Set<String> dorsalesUsados = new HashSet<>();

        for (int i = 0; i < numCoches; i++) {
            System.out.println("\nDatos del Coche #" + (i + 1));
            System.out.print("  Marca: ");
            String marca = scanner.nextLine();
            System.out.print("  Modelo: ");
            String modelo = scanner.nextLine();
            
            String dorsal;
            do {
                dorsal = String.format("%02d", random.nextInt(99) + 1);
            } while (dorsalesUsados.contains(dorsal));
            dorsalesUsados.add(dorsal);
            
            System.out.println("  Dorsal asignado: " + dorsal);

            coches.add(new Coche(marca, modelo, dorsal));
        }

        this.campeonato = new Campeonato(coches);
    }

    public void iniciar() {
        if (campeonato == null) throw new IllegalStateException("Campeonato no configurado.");

        int numCarreras = leerEntero("\n¿Cuántas carreras tendrá el campeonato? ", 1, 10);

        for (int i = 1; i <= numCarreras; i++) {
            double distancia = 200.0 + (random.nextDouble() * 800.0);

            Carrera carreraActual = new Carrera(i, distancia, campeonato.getInscritos());

            esperarConfirmacionUsuario(i);
            carreraController.simular(carreraActual);
            
            System.out.println("\nPresione ENTER para ver la clasificación general...");
            scanner.nextLine();
            
            mostrarClasificacionGeneral();
        }

        anunciarGanador();
    }

    private void mostrarClasificacionGeneral() {
        System.out.println("\n=== CLASIFICACIÓN GENERAL ===");
        List<Coche> ranking = campeonato.obtenerClasificacionGeneral();

        System.out.printf("%-5s %-25s %-10s %-10s%n", "Pos", "Coche", "Dorsal", "Puntos");
        System.out.println("-------------------------------------------------------");

        for (int i = 0; i < ranking.size(); i++) {
            Coche c = ranking.get(i);
            System.out.printf("%-5d %-25s %-10s %-10d%n",
                    (i + 1), c.getMarca() + " " + c.getModelo(), c.getDorsal(), c.getPuntosAcumulados());
        }
        System.out.println("-------------------------------------------------------");
    }

    private void anunciarGanador() {
        List<Coche> ranking = campeonato.obtenerClasificacionGeneral();
        Coche ganador = ranking.getFirst();

        System.out.println("\n***********************************************");
        System.out.println("   CAMPEÓN: " + ganador.getMarca().toUpperCase() + " " + ganador.getModelo().toUpperCase() + " (" + ganador.getDorsal() + ")");
        System.out.println("***********************************************");
    }

    private int leerEntero(String mensaje, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) return valor;
            } else {
                scanner.next();
            }
            System.out.println("  [!] Entrada inválida (Rango: " + min + "-" + max + ")");
        }
    }

    private void esperarConfirmacionUsuario(int idCarrera) {
        System.out.println("\nPresione ENTER para iniciar la Carrera " + idCarrera + "...");
        scanner.nextLine();
    }
}