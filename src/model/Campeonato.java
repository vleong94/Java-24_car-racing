package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public record Campeonato(List<Coche> inscritos) {

    public List<Coche> obtenerClasificacionGeneral() {
        List<Coche> ranking = new ArrayList<>(inscritos);
        ranking.sort(Comparator.comparingInt(Coche::getPuntosAcumulados).reversed());
        return ranking;
    }

    public List<Coche> getInscritos() {
        return inscritos;
    }
}