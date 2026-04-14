package com.example;

public class JardinBotanico implements EspacioCultural {

    final String Lugar = "Jardín Botánico de Medellín";
    final String Horario = "Lunes a Domingo de 9:00 a.m. a 5:00 p.m.";
    final String RequisitoEntrada = "\n     Entrada general: $10.000 COP\n     Entrada reducida: $5.000 COP (estudiantes, adultos mayores, niños)";
    final String ActividadPrincipal = "Exploración de la biodiversidad y la naturaleza a través de jardines temáticos, senderos ecológicos y actividades educativas.";
    
    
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
