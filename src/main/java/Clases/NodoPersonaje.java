package Clases;


import Clases.Personaje;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gerson Mtt
 */
public class NodoPersonaje {
    public Personaje personaje;
    public NodoPersonaje siguiente;

    public NodoPersonaje(Personaje p) {
        this.personaje = p;
        this.siguiente = null;
    }
}
