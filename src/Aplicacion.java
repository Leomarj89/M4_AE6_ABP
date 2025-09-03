package com;

import com.clases.*;

public class Aplicacion {
    public static void main(String[] args) {
        // Instancias
        Empleado empleado = new Empleado("Ana Pérez", 1, 15.5);
        Gerente gerente = new Gerente("Luis Gómez", 2, 20.0, 1500);
        Director director = new Director("Carla Rojas", 3, 25.0, 2500, 5000);

        // Mostrar información
        empleado.mostrarInformacion();
        gerente.mostrarInformacion();
        director.mostrarInformacion();
    }
}