package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class DetalleCompra {

    private String zona;
    private int cantidadBoletas;
    private double valorUnitario;

    private Evento evento;
    private Seccion seccion;

    public DetalleCompra(){
    }

    public DetalleCompra(String zona,int cantidadBoletas,double valorUnitario, Evento evento, Seccion seccion){
        this.zona=zona;
        this.cantidadBoletas=cantidadBoletas;
        this.valorUnitario=valorUnitario;
        this.evento=evento;
        this.seccion=seccion;
    }
}

