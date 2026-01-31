package model;

import java.util.ArrayList;
import java.util.List;

public class Carrera {

    private final int idCarrera;
    private final double distanciaMeta;
    private final List<Coche> participantes;
    private boolean finalizada;

    public Carrera(int idCarrera, double distanciaMeta, List<Coche> cochesInscritos) {
        this.idCarrera = idCarrera;
        this.distanciaMeta = distanciaMeta;
        this.participantes = new ArrayList<>(cochesInscritos);
        this.finalizada = false;
    }

    public boolean verificarEstadoTerminacion() {
        boolean metaAlcanzada = participantes.stream()
                .anyMatch(c -> c.getKilometrosRecorridos() >= distanciaMeta);

        if (metaAlcanzada) {
            this.finalizada = true;
        }
        return finalizada;
    }

    public void prepararParrilla() {
        participantes.forEach(Coche::resetearDistancia);
        finalizada = false;
    }

    public int getIdCarrera() { return idCarrera; }
    public double getDistanciaMeta() { return distanciaMeta; }
    public List<Coche> getParticipantes() { return participantes; }
}