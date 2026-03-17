package org.Aplicacionboletas.persistencia;

import org.Aplicacionboletas.dto.Pago;
import java.util.ArrayList;
import java.util.List;

public class PagoDAO {

    private List<Pago> pagos = new ArrayList<>();

    public void registrarPago(Pago pago){
        pagos.add(pago);
    }

    public Pago obtenerPagoPorCompra(int idCompra){

        for(Pago pago : pagos){
            if(pago.getCompra().getIdCompra() == idCompra){
                return pago;
            }
        }

        return null;
    }
}