package org.example.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter

public class Compra {

    private int idCompra;
    private Date fechaCompra;
    private Date fechaLimitePago;
    private EstadoCompra estado;
    private Double valorTotal;
}
