package org.Aplicacionboletas.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {

    private Properties propiedades;

    // Cargar archivo de configuración
    public void cargarPropiedades() {
        propiedades = new Properties();
        try {
            propiedades.load(new FileInputStream("config.properties"));
        } catch (IOException e) {
            System.out.println("Error cargando propiedades: " + e.getMessage());
        }
    }

    // Obtener valor por clave
    public String getValorPropiedad(String clave) {
        if (propiedades == null) {
            return null;
        }
        return propiedades.getProperty(clave);
    }
}
