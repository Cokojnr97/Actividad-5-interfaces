package com.example;

public class JardinBotanico implements EspacioCultural {
    private static final String Lugar = "Jardín Botánico de Medellín";
    private static final String Horario = "Lunes a Domingo de 9:00 a.m. a 5:00 p.m.";
    private static final String RequisitoEntrada = "\n     Entrada general: $10.000 COP\n     Entrada reducida: $5.000 COP (estudiantes, adultos mayores, niños)";
    private static final String ActividadPrincipal = "Exploración de la biodiversidad y la naturaleza a través de jardines temáticos, senderos ecológicos y actividades educativas.";

    @Override
    public String obtenerNombreLugar() {
        return Lugar;
    }

    @Override
    public void mostrarHorario() {
        System.out.println("Horario: " + Horario);
    }

    @Override
    public String obtenerRequisitoEntrada() {
        // devolver solo la información; impresión la maneja quien llame
        return RequisitoEntrada;
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: " + ActividadPrincipal);
    }

}
