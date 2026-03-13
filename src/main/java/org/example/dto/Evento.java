package org.example.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter
public class Evento {

    private int idEvento;
    private String nombre;
    private Date fecha;
    private String hora;
    private String lugar;
    private String patrocinador;
    private Double valorBase;
    private int totalBoletas;


    public boolean esEventoVigente() {
        Date fechaActual = new Date();

        if (fecha.after(fechaActual) && totalBoletas > 0) {
            return true;
        } else {
            return false;
        }
    }
}
