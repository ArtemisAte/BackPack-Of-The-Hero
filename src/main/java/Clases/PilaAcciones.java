/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Gerson Mtt
 */
public class PilaAcciones {
    // Nodo interno simple solo para Strings
    private class NodoString {
        String accion;
        NodoString siguiente;
        public NodoString(String accion) { this.accion = accion; }
    }

    private NodoString tope;

    public void push(String accion) {
        NodoString nuevo = new NodoString(accion);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public String pop() {
        if (tope == null) return null;
        String accion = tope.accion;
        tope = tope.siguiente;
        return accion;
    }

    public boolean estaVacia() {
        return tope == null;
    }
}
