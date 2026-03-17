package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter

public class Compra {


    private int idCompra;
    private Date fechaCompra;
    private Date fechaLimitePago;
    private EstadoCompra estado;
    private Double valorTotal;


    private Usuario usuario;
    private List<DetalleCompra> detalles;
    private Pago pago;


    public Compra() {
    }

    public Compra (int idCompra, Date fechaCompra, Date fechaLimitePago, EstadoCompra estado,double valorTotal){
        this.fechaCompra=fechaCompra;
        this.idCompra=idCompra;
        this.fechaLimitePago=fechaLimitePago;
        this.estado=estado;
        this.valorTotal=valorTotal;

    }

}
