package Clases;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gerson Mtt
 */
public class ColaObjetos {
    private NodoLista frente;
    private NodoLista finalCola;

    // Encolar (Agregar al final)
    public void enqueue(Objeto o) {
        NodoLista nuevo = new NodoLista(o);
        if (frente == null) {
            frente = nuevo;
            finalCola = nuevo;
        } else {
            finalCola.siguiente = nuevo;
            finalCola = nuevo;
        }
    }

    // Desencolar (Sacar del frente)
    public Objeto dequeue() {
        if (frente == null) return null;
        
        Objeto dato = frente.objeto;
        frente = frente.siguiente;
        
        if (frente == null) {
            finalCola = null;
        }
        return dato;
    }

    public boolean estaVacia() {
        return frente == null;
    }
}
