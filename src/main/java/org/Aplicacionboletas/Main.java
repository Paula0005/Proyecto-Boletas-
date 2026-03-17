package org.Aplicacionboletas;

import org.Aplicacionboletas.dto.*;
import org.Aplicacionboletas.persistencia.*;

import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Crear DAO
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        EventoDAO eventoDAO = new EventoDAO();
        CompraDAO compraDAO = new CompraDAO();
        PagoDAO pagoDAO = new PagoDAO();

        // Crear usuario
        Usuario usuario = new Usuario();
        usuario.setNombre("Daniel");
        usuario.setCedula("12345");

        usuarioDAO.guardarUsuario(usuario);

        // Crear evento
        Evento evento = new Evento();
        evento.setIdEvento(1);
        evento.setNombre("Concierto");
        evento.setFecha(new Date());
        evento.setHora("20:00");
        evento.setLugar("Bogotá");
        evento.setPatrocinador("Empresa X");
        evento.setValorBase(100000.0);
        evento.setTotalBoletas(100);

        eventoDAO.guardarEvento(evento);

        // Crear compra
        Compra compra = new Compra();
        compra.setIdCompra(1);
        compra.setFechaCompra(new Date());
        compra.setFechaLimitePago(new Date());
        compra.setEstado(EstadoCompra.RESERVADO);
        compra.setValorTotal(200000.0);
        compra.setUsuario(usuario);

        compraDAO.guardarCompra(compra);

        // Registrar pago
        Pago pago = new Pago();
        pago.setNumeroComprobante("PAGO123");
        pago.setMetodoPago(MetodoPago.PSE);
        pago.setValorPago(200000.0);
        pago.setFechaPago(new Date());
        pago.setCompra(compra);

        pagoDAO.registrarPago(pago);

        // Consultar compras del usuario
        List<Compra> compras = compraDAO.obtenerComprasPorUsuario("12345");

        System.out.println("Compras del usuario: " + compras.size());

        // Buscar pago de la compra
        Pago pagoEncontrado = pagoDAO.obtenerPagoPorCompra(1);

        if (pagoEncontrado != null) {
            System.out.println("Pago encontrado: " + pagoEncontrado.getNumeroComprobante());
        }

    }
}