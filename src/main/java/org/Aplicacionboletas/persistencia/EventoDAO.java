package org.Aplicacionboletas.persistencia;

import org.Aplicacionboletas.dto.Evento;
import java.util.ArrayList;
import java.util.List;

    public class EventoDAO {

        private List<Evento> eventos = new ArrayList<>();

        public void guardarEvento(Evento evento){
            eventos.add(evento);
        }

        public List<Evento> obtenerEventos(){
            return eventos;
        }
    }

