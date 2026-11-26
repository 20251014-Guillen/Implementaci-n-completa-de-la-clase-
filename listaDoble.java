/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nodod;

public class listaDoble {

    NodoD cabeza;
    NodoD cola;
    int tamanio;

    public listaDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int obtenerTamanio() {
        return tamanio;
    }

    public void insertarInicio(int dato) {
        NodoD nuevo = new NodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }

        tamanio++;
    }

    public void insertarFinal(int dato) {
        NodoD nuevo = new NodoD(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }

        tamanio++;
    }

    public void insertarEnPosicion(int pos, int dato) {
        if (pos < 0 || pos > tamanio) {
            System.out.println("Posicion no valida");
            return;
        }

        if (pos == 0) {
            insertarInicio(dato);
            return;
        }

        if (pos == tamanio) {
            insertarFinal(dato);
            return;
        }

        NodoD nuevo = new NodoD(dato);
        NodoD actual = cabeza;

        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }

        nuevo.anterior = actual.anterior;
        nuevo.siguiente = actual;

        actual.anterior.siguiente = nuevo;
        actual.anterior = nuevo;

        tamanio++;
    }

    public boolean eliminarInicio() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.siguiente;
            cabeza.anterior = null;
        }

        tamanio--;
        return true;
    }

    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }

        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.anterior;
            cola.siguiente = null;
        }

        tamanio--;
        return true;
    }

    public boolean eliminarPorValor(int x) {
        if (estaVacia()) {
            return false;
        }

        NodoD actual = cabeza;

        while (actual != null && actual.dato != x) {
            actual = actual.siguiente;
        }

        if (actual == null) {
            return false;
        }

        if (actual == cabeza) {
            return eliminarInicio();
        }

        if (actual == cola) {
            return eliminarUltimo();
        }

        actual.anterior.siguiente = actual.siguiente;
        actual.siguiente.anterior = actual.anterior;

        tamanio--;
        return true;
    }

    public int eliminarEnPosicion(int pos) {
        if (pos < 0 || pos >= tamanio) {
            return -1;
        }

        if (pos == 0) {
            int dato = cabeza.dato;
            eliminarInicio();
            return dato;
        }

        if (pos == tamanio - 1) {
            int dato = cola.dato;
            eliminarUltimo();
            return dato;
        }

        NodoD actual = cabeza;

        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }

        int dato = actual.dato;

        actual.anterior.siguiente = actual.siguiente;
        actual.siguiente.anterior = actual.anterior;

        tamanio--;

        return dato;
    }

    public void insertarOrdenado(int dato) {
        if (estaVacia()) {
            insertarInicio(dato);
            return;
        }

        if (dato <= cabeza.dato) {
            insertarInicio(dato);
            return;
        }

        if (dato >= cola.dato) {
            insertarFinal(dato);
            return;
        }

        NodoD nuevo = new NodoD(dato);
        NodoD actual = cabeza;

        while (actual != null && actual.dato < dato) {
            actual = actual.siguiente;
        }

        nuevo.anterior = actual.anterior;
        nuevo.siguiente = actual;

        actual.anterior.siguiente = nuevo;
        actual.anterior = nuevo;

        tamanio++;
    }

    public void imprimirAdelante() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }

        NodoD actual = cabeza;

        System.out.print("Lista hacia adelante: ");

        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        }

        System.out.println("null");
    }

    public void imprimirAtras() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }

        NodoD actual = cola;

        System.out.print("Lista hacia atras: ");

        while (actual != null) {
            System.out.print(actual.dato + " <-> ");
            actual = actual.anterior;
        }

        System.out.println("null");
    }
}
