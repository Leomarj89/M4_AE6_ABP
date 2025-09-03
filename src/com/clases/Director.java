package com.clases;

public class Director extends Gerente {
    private double acciones;

    // Constructor
    public Director(String nombre, int id, double salarioBase, double bono, double acciones) {
        super(nombre, id, salarioBase, bono);
        this.acciones = acciones;
    }

    // Sobrescribe el método calcularSalarioTotal
    @Override
    public double calcularSalarioTotal() {
        return getSalarioBase() * 160 + acciones + (super.calcularSalarioTotal() - getSalarioBase() * 160);
    }

    // Mostrar información
    @Override
    public void mostrarInformacion() {
        System.out.println("Director:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("ID: " + getId());
        System.out.println("Salario Base: " + getSalarioBase());
        System.out.println("Acciones: " + acciones);
        System.out.println("Salario Total: " + calcularSalarioTotal());
        System.out.println("---------------------------");
    }
}