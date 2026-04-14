package com.example;

public class ParqueExplora implements EspacioCultural {

    final String Lugar = "Parque Explora";
    final String Horario = "Lunes a Domingo de 9:00 a.m. a 6:00 p.m.";
    final String RequisitoEntrada = "\n     Entrada general: $20.000 COP\n     Entrada reducida: $10.000 COP (estudiantes, adultos mayores, niños)";
    final String ActividadPrincipal = "Exploración interactiva de la ciencia y la tecnología a través de exhibiciones, talleres y actividades educativas.";
    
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

   



