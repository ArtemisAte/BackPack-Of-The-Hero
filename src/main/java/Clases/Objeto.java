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
public class Objeto implements Comparable<Objeto>{
    private String id;
    private String nombre;
    private String tipo;
    private String descripcion;
    private int prioridad; // 1: Legendario, 2: Épico, 3: Raro, 4: Común
    
    public Objeto(String id, String nombre, String tipo, String descripcion, String rareza){
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.prioridad = asignarPrioridad(rareza);
    }
    
    private int asignarPrioridad(String rareza) {
        // Normalizamos el texto para evitar errores de mayúsculas/acentos
        String r = rareza.toLowerCase().trim();
        if (r.contains("legendario")) return 1;
        if (r.contains("epico")) return 2;
        if (r.contains("raro")) return 3;
        return 4; // Común
    }

    // Getters necesarios para la JTable
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getPrioridad() { return prioridad; }
    
    // 2. Método clave para la Persistencia (Guardado en archivos .txt) 
    public String toFileLine() {
        return id + ";" + nombre + ";" + tipo + ";" + descripcion + ";" + getRarezaNombre();
    }

    private String getRarezaNombre() {
        switch(prioridad) {
            case 1: return "Legendario";
            case 2: return "Epico";
            case 3: return "Raro";
            default: return "Comun";
        }
    }
    
    public String getDescripcion() { return descripcion; }
    
    @Override 
    public int compareTo(Objeto otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }
}
