package com.mycompany.arbolbinarioe;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinario<L extends Comparable<L>> {

    private Nodo<L> raiz;
    private List<L> ordenInsercion;

    public ArbolBinario() {
        this.raiz = null;
        this.ordenInsercion = new ArrayList<>();
    }

    public void insertar(L valor) {
        ordenInsercion.add(valor);      // guarda el orden
        raiz = insertarRec(raiz, valor);
    }

    private Nodo<L> insertarRec(Nodo<L> actual, L valor) {
        if (actual == null) return new Nodo<>(valor);

        int cmp = valor.compareTo(actual.valor);

        if (cmp < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (cmp > 0) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }
        return actual;
    }

    public void mostrar() {
        for (L valor : ordenInsercion) {
            System.out.println(valor);
        }
    }

    public void mostrarOrdenado() {
        mostrarInorden(raiz);
    }

    private void mostrarInorden(Nodo<L> actual) {
        if (actual == null) return;
        mostrarInorden(actual.izquierdo);
        System.out.println(actual.valor);
        mostrarInorden(actual.derecho);
    }

    // Preorden
    public void preorden() {
        preordenRec(raiz);
    }

    private void preordenRec(Nodo<L> actual) {
        if (actual == null) return;
        System.out.println(actual.valor);
        preordenRec(actual.izquierdo);
        preordenRec(actual.derecho);
    }

    // Inorden 
    public void inorden() {
        inordenRec(raiz);
    }

    private void inordenRec(Nodo<L> actual) {
        if (actual == null) return;
        inordenRec(actual.izquierdo);
        System.out.println(actual.valor);
        inordenRec(actual.derecho);
    }

    // Postorden
    public void postorden() {
        postordenRec(raiz);
    }

    private void postordenRec(Nodo<L> actual) {
        if (actual == null) return;
        postordenRec(actual.izquierdo);
        postordenRec(actual.derecho);
        System.out.println(actual.valor);
    }

    public boolean buscar(L valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo<L> actual, L valor) {
        if (actual == null) return false;

        int cmp = valor.compareTo(actual.valor);

        if (cmp == 0) return true;
        if (cmp < 0) return buscarRec(actual.izquierdo, valor);
        return buscarRec(actual.derecho, valor);
    }

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(Nodo<L> actual) {
        if (actual == null) return 0;
        return 1 + contarNodosRec(actual.izquierdo)
                 + contarNodosRec(actual.derecho);
    }

    // Definición por nodos (raíz = 1)
    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(Nodo<L> actual) {
        if (actual == null) return 0;
        return 1 + Math.max(
                alturaRec(actual.izquierdo),
                alturaRec(actual.derecho)
        );
    }

}

