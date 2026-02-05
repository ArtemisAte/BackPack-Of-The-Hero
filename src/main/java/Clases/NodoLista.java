/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author P3E005-L
 */
public class NodoLista {
    public Objeto objeto;
    public NodoLista siguiente;

    public NodoLista(Objeto objeto) {
        this.objeto = objeto;
        this.siguiente = null;
    }
}

