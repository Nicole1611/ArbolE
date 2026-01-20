/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arbolbinarioe;

public class ArbolBinarioE {

    public static void main(String[] args) {
    ArbolBinario<Persona> arbol = new ArbolBinario<>();


        arbol.insertar(new Persona("220103", "Ana", 20));
        arbol.insertar(new Persona("220101", "Luis", 22));
        arbol.insertar(new Persona("220105", "Carlos", 19));
        arbol.insertar(new Persona("230102", "Maria", 21));

        System.out.println("Orden de insercion:");
        arbol.mostrar();

        System.out.println("\nPreorden:");
        arbol.preorden();

        System.out.println("\nInorden (ordenado):");
        arbol.inorden();

        System.out.println("\nPostorden:");
        arbol.postorden();

        System.out.println("\nMostrar ordenado:");
        arbol.mostrarOrdenado();

        System.out.println("\nBuscar 0101:");
        System.out.println(
            arbol.buscar(new Persona("0101", "", 0))
        );

        System.out.println("\nBuscar 0109:");
        System.out.println(
            arbol.buscar(new Persona("0109", "", 0))
        );

        System.out.println("\nCantidad de nodos:");
        System.out.println(arbol.contarNodos());

        System.out.println("\nAltura del arbol:");
        System.out.println(arbol.altura());
    }
}
