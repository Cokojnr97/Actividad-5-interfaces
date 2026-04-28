package com.example;

public class ParqueExplora implements EspacioCultural {

    private static final String Lugar = "Parque Explora";
    private static final String Horario = "Lunes a Domingo de 9:00 a.m. a 6:00 p.m.";
    private static final String RequisitoEntrada = "\n     Entrada general: $20.000 COP\n     Entrada reducida: $10.000 COP (estudiantes, adultos mayores, niños)";
    private static final String ActividadPrincipal = "Exploración interactiva de la ciencia y la tecnología a través de exhibiciones, talleres y actividades educativas.";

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
        return RequisitoEntrada;
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: " + ActividadPrincipal);
    }

}

   



