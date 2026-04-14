package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    final String Lugar = "Museo de Antioquia";
    final String Horario = "Lunes a Domingo de 10:00 a.m. a 6:00 p.m.";
    final String RequisitoEntrada = "\n     Entrada general: $15.000 COP\n     Entrada reducida: $7.000 COP (estudiantes, adultos mayores, niños)";
    final String ActividadPrincipal = "Exhibición de arte y cultura con énfasis en la historia y el patrimonio de Antioquia.";
    
    @Override
    public void mostrarLugar() {
        System.out.println("Lugar: " + Lugar);
    }
    @Override
    public void mostrarHorario() {
        System.out.println("Horario: " + Horario);
    }
    @Override
    public String obtenerRequisitoEntrada() {
        System.out.println("Requisito de entrada: " + RequisitoEntrada);
        return RequisitoEntrada;
    }
    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad principal: " + ActividadPrincipal);
    }

}
