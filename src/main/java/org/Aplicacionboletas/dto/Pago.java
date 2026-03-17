package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
@Getter
@Setter

public class Pago {

    private String numeroComprobante;
    private MetodoPago metodoPago;
    private Double valorPago;
    private Date fechaPago;

    private Compra compra;

    public Pago(){

    }

    public Pago(String numeroComprobante, MetodoPago metodoPago,double valorPago,Date fechaPago, Compra compra){
        this.numeroComprobante=numeroComprobante;
        this.metodoPago=metodoPago;
        this.valorPago=valorPago;
        this.fechaPago=fechaPago;
        this.compra=compra;
    }
}
