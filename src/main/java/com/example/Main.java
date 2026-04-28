package com.example;

public class Main {
    public static void main(String[] args) {
        
        java.util.ArrayList<EspacioCultural> espaciosCulturales = new java.util.ArrayList<>();

        espaciosCulturales.add(new MuseoDeAntioquia());
        espaciosCulturales.add(new ParqueExplora());
        espaciosCulturales.add(new JardinBotanico());
        
        for (EspacioCultural espacio : espaciosCulturales) {

            System.out.println("Lugar: " + espacio.obtenerNombreLugar());
            espacio.mostrarHorario();
            String requisito = espacio.obtenerRequisitoEntrada();
            System.out.println("Requisito de entrada: " + requisito);
            espacio.realizarActividadPrincipal();
            System.out.println("---- ----------------------------- ----");
        }

    }

}