package com.clases;

public class Gerente extends Empleado {
    private double bono;

    // Constructor
    public Gerente(String nombre, int id, double salarioBase, double bono) {
        super(nombre, id, salarioBase);
        this.bono = bono;
    }

    // Sobrescribe el método calcularSalarioTotal
    @Override
    public double calcularSalarioTotal() {
        return getSalarioBase() * 160 + bono;
    }

    // Mostrar información
    @Override
    public void mostrarInformacion() {
        System.out.println("Gerente:");
        System.out.println("Nombre: " + getNombre());
        System.out.println("ID: " + getId());
        System.out.println("Salario Base: " + getSalarioBase());
        System.out.println("Bono: " + bono);
        System.out.println("Salario Total: " + calcularSalarioTotal());
        System.out.println("---------------------------");
    }
}