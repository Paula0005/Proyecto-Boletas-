package org.Aplicacionboletas.util;

import java.util.Calendar;
import java.util.Date;

public class FechaUtil {

    // Devuelve la fecha actual
    public static Date fechaActual() {
        return new Date();
    }

    // Suma horas a una fecha
    public static Date sumarHoras(Date fecha, int horas) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.add(Calendar.HOUR, horas);
        return cal.getTime();
    }
}