/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolbinarioe;


public class Persona implements Comparable<Persona> {

    private String cedula;
    private String nombre;
    private int edad;

    public Persona(String cedula, String nombre, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    // CLAVE para el ABB
    @Override
    public int compareTo(Persona otra) {
        return this.cedula.compareTo(otra.cedula);
    }

    @Override
    public String toString() {
        return cedula + " - " + nombre + " (" + edad + ")";
    }
}
