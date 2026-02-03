/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Gerson Mtt
 */
public class Personaje {
    private String nombre;
    private String id;
    private int fuerza;
    private String poder;
    private int nivel;

    public Personaje(String nombre, String id, int fuerza, String poder, int nivel) {
        this.nombre = nombre;
        this.id = id;
        this.fuerza = fuerza;
        this.poder = poder;
        this.nivel = nivel;
    }

    // Getters para la tabla
    public String getNombre() { return nombre; }
    public String getId() { return id; }
    public int getFuerza() { return fuerza; }
    public String getPoder() { return poder; }
    public int getNivel() { return nivel; }
}
