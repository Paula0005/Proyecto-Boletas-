package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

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


    private List<Seccion> secciones;


    public Evento(){
    }

    public Evento(int idEvento, String nombre, Date fecha, String hora, String lugar,
                  String patrocinador, Double valorBase, int totalBoletas, List<Seccion> secciones) {

        this.idEvento = idEvento;
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.patrocinador = patrocinador;
        this.valorBase = valorBase;
        this.totalBoletas = totalBoletas;
        this.secciones = secciones;
    }


    public boolean esEventoVigente() {
        Date fechaActual = new Date();

        if (fecha.after(fechaActual) && totalBoletas > 0) {
            return true;
        } else {
            return false;



        }
    }
}
