/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nodod;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        listaDoble lista = new listaDoble();

        int opcion;
        int dato;
        int pos;

        do {
            System.out.println("\n===== LISTA DOBLEMENTE LIGADA =====");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Insertar en una posicion");
            System.out.println("4. Eliminar al inicio");
            System.out.println("5. Eliminar el ultimo");
            System.out.println("6. Eliminar por valor");
            System.out.println("7. Eliminar en una posicion");
            System.out.println("8. Insertar ordenado");
            System.out.println("9. Imprimir hacia adelante");
            System.out.println("10. Imprimir hacia atras");
            System.out.println("11. Mostrar tamanio");
            System.out.println("12. Comprobar si esta vacia");
            System.out.println("13. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();
                    lista.insertarInicio(dato);
                    System.out.println("Dato insertado al inicio");
                    break;

                case 2:
                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();
                    lista.insertarFinal(dato);
                    System.out.println("Dato insertado al final");
                    break;

                case 3:
                    System.out.print("Ingresa la posicion: ");
                    pos = teclado.nextInt();

                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();

                    lista.insertarEnPosicion(pos, dato);
                    break;

                case 4:
                    if (lista.eliminarInicio()) {
                        System.out.println("Se elimino el primer elemento");
                    } else {
                        System.out.println("La lista esta vacia");
                    }
                    break;

                case 5:
                    if (lista.eliminarUltimo()) {
                        System.out.println("Se elimino el ultimo elemento");
                    } else {
                        System.out.println("La lista esta vacia");
                    }
                    break;

                case 6:
                    System.out.print("Ingresa el valor a eliminar: ");
                    dato = teclado.nextInt();

                    if (lista.eliminarPorValor(dato)) {
                        System.out.println("Valor eliminado correctamente");
                    } else {
                        System.out.println("No se encontro el valor");
                    }
                    break;

                case 7:
                    System.out.print("Ingresa la posicion a eliminar: ");
                    pos = teclado.nextInt();

                    dato = lista.eliminarEnPosicion(pos);

                    if (dato != -1) {
                        System.out.println("Dato eliminado: " + dato);
                    } else {
                        System.out.println("Posicion no valida");
                    }
                    break;

                case 8:
                    System.out.print("Ingresa el dato: ");
                    dato = teclado.nextInt();

                    lista.insertarOrdenado(dato);
                    System.out.println("Dato insertado ordenadamente");
                    break;

                case 9:
                    lista.imprimirAdelante();
                    break;

                case 10:
                    lista.imprimirAtras();
                    break;

                case 11:
                    System.out.println("Tamanio de la lista: "
                            + lista.obtenerTamanio());
                    break;

                case 12:
                    if (lista.estaVacia()) {
                        System.out.println("La lista esta vacia");
                    } else {
                        System.out.println("La lista contiene elementos");
                    }
                    break;

                case 13:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (opcion != 13);

        teclado.close();
    }
}