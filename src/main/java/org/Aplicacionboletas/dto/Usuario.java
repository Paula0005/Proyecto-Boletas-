package org.Aplicacionboletas.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Usuario {


    private String nombre;
    private String cedula;

    public Usuario(){

    }

    public Usuario (String nombre, String cedula){
        this.nombre=nombre;
        this.cedula=cedula;
    }
}
