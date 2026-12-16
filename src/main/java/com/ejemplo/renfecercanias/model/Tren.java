package com.ejemplo.renfecercanias.model;

public class Tren {

    private String horaSalida;
    private String origen;
    private String horaLlegada;
    private String destino;

    public Tren(String horaSalida, String origen, String horaLlegada, String destino) {
        this.horaSalida = horaSalida;
        this.origen = origen;
        this.horaLlegada = horaLlegada;
        this.destino = destino;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public String getOrigen() {
        return origen;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public String getDestino() {
        return destino;
    }
}
