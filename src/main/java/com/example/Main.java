package com.example;

public class Main {
    public static void main(String[] args) {
        
        java.util.ArrayList<EspacioCultural> espaciosCulturales = new java.util.ArrayList<>();

        espaciosCulturales.add(new MuseoDeAntioquia());
        espaciosCulturales.add(new ParqueExplora());
        espaciosCulturales.add(new JardinBotanico());
        
        for (EspacioCultural espacio : espaciosCulturales) {
            espacio.mostrarLugar();
            espacio.mostrarHorario();
            espacio.obtenerRequisitoEntrada();
            espacio.realizarActividadPrincipal();
            System.out.println("---- ----------------------------- ----");
        }

    }

}