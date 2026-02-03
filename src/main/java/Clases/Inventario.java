/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Gerson Mtt
 */
public class Inventario {
private List<Objeto> mochila;
    private Stack<Objeto> historialAcciones; // Para deshacer acciones 
    private Queue<String> registroOrdenUso; // Para registrar el orden de uso 
    private final int CAPACIDAD_MAXIMA = 10; // Límite de supervivencia
    
    public static Inventario instancia = new Inventario();
    
    public Inventario() {
        this.mochila = new ArrayList<>();
        this.historialAcciones = new Stack<>();
        this.registroOrdenUso = new LinkedList<>(); // Implementación de Cola 
        cargarDesdeArchivo(); // Recupera la mochila al iniciar el juego
    }
    
    

public boolean agregarObjeto(Objeto obj) {
        if (mochila.size() < CAPACIDAD_MAXIMA) {
            mochila.add(obj);
            Collections.sort(mochila); // Priorización por rareza 
            guardarEnArchivo(); // Persistencia inmediata
            return true;
        }
        return false; // Error: Capacidad limitada excedida 
    }

    public void eliminarObjeto(int index) {
        if (index >= 0 && index < mochila.size()) {
            Objeto eliminado = mochila.remove(index);
            historialAcciones.push(eliminado); // Soporte para deshacer 
            guardarEnArchivo();
        }
    }

    public void deshacerEliminacion() {
        if (!historialAcciones.isEmpty()) {
            mochila.add(historialAcciones.pop());
            Collections.sort(mochila);
            guardarEnArchivo();
        } else {
            JOptionPane.showMessageDialog(null, "No hay acciones para deshacer.");
        }
    }
    
    public List<Objeto> buscarPorNombre(String nombre) {
        List<Objeto> resultados = new ArrayList<>();
        for (Objeto obj : mochila) {
            if (obj.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(obj);
            }
        }
        return resultados;
    }

    public Objeto buscarPorID(String id) {
        for (Objeto obj : mochila) {
            if (obj.getId().equalsIgnoreCase(id)) {
                return obj;
            }
        }
        return null;
    }
    
    // Requisito: Registrar el orden de uso 
    public void usarObjeto(int index) {
        if (index >= 0 && index < mochila.size()) {
            Objeto obj = mochila.get(index);
            registroOrdenUso.add("Usado: " + obj.getNombre() + " el " + new Date());
            // Aquí iría la lógica de si el objeto desaparece o es temporal 
        }
    }

    // --- LÓGICA DE PERSISTENCIA (Archivos .txt) ---

    public void guardarEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Recursos/inventario.txt"))) {
            for (Objeto obj : mochila) {
                bw.write(obj.getId() + ";" + obj.getNombre() + ";" + obj.getTipo() + ";" + obj.getPrioridad());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar inventario: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo() {
        File file = new File("Recursos/inventario.txt");
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            mochila.clear();
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                // Convertimos el número de prioridad de vuelta a String para el constructor
                String rareza = traducirPrioridad(Integer.parseInt(d[3]));
                mochila.add(new Objeto(d[0], d[1], d[2], "Cargado desde archivo", rareza));
            }
            Collections.sort(mochila);
        } catch (Exception e) {
            System.err.println("Error al cargar inventario: " + e.getMessage());
        }
    }

    private String traducirPrioridad(int p) {
        if (p == 1) return "legendario";
        if (p == 2) return "epico";
        if (p == 3) return "raro";
        return "comun";
    }
    
    public List<Objeto> getMochila() { return mochila; }
    public Queue<String> getRegistroUso() { return registroOrdenUso; }
}
