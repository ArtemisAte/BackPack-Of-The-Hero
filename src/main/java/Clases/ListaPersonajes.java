/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Gerson Mtt
 */
public class ListaPersonajes {
    public static List<Personaje> personajes = new ArrayList<>();
    
    public static void agregar(Personaje p) {
        personajes.add(p);
    }
}
