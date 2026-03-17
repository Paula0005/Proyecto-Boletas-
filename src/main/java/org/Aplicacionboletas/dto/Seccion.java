package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Seccion {

    private String nombre;
    private int boletasDisponibles;
    private double valorBoletas;

    public Seccion () {
    }

    public Seccion (String nombre, int boletasDisponibles, double valorBoletas){
        this.nombre=nombre;
        this.boletasDisponibles=boletasDisponibles;
        this.valorBoletas=valorBoletas;
    }

}

