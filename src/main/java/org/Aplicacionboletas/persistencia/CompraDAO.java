package org.Aplicacionboletas.persistencia;

import org.Aplicacionboletas.dto.Compra;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    private List<Compra> compras = new ArrayList<>();

    public void guardarCompra(Compra compra){
        compras.add(compra);
    }

    public List<Compra> obtenerComprasPorUsuario(String cedula){

        List<Compra> resultado = new ArrayList<>();

        for(Compra compra : compras){
            if(compra.getUsuario().getCedula().equals(cedula)){
                resultado.add(compra);
            }
        }

        return resultado;
    }
}