/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import java.io.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Gerson Mtt
 */
public class Inventario {
    // ESTRUCTURAS PROPIAS (Sin librerías)
    private ListasSimples mochila;      // Lista enlazada para los objetos
    private PilaAcciones historial;     // Pila para deshacer
    private ColaObjetos colaProcesos;   // Cola (puedes usarla para objetos por revisar/usar)
    private ArbolBST indiceBusqueda;    // Árbol para búsquedas rápidas por nombre
    
    private final int CAPACIDAD_MAXIMA = 10;
    private int cantidadActual = 0; // Necesitamos contar manualmente
    
    public static Inventario instancia = new Inventario();
    
    public Inventario() {
        this.mochila = new ListasSimples();
        this.historial = new PilaAcciones();
        this.colaProcesos = new ColaObjetos();
        this.indiceBusqueda = new ArbolBST();
        cargarDesdeArchivo(); 
    }

    public boolean agregarObjeto(Objeto obj) {
        if (cantidadActual < CAPACIDAD_MAXIMA) {
            // 1. Agregar a la Lista (Mochila principal)
            mochila.insertar(obj);
            
            // 2. Agregar al Árbol (Para búsquedas rápidas)
            indiceBusqueda.insertar(obj);
            
            // 3. Registrar en Cola (Simulando un log de entrada)
            colaProcesos.enqueue(obj); 
            
            cantidadActual++;
            guardarEnArchivo();
            return true;
        }
        return false;
    }

    public void eliminarObjeto(String nombre) {
        // Buscamos primero si existe con el Árbol (¡Justificación técnica!)
        Objeto encontrado = indiceBusqueda.buscar(nombre);
        
        if (encontrado != null) {
            mochila.eliminar(nombre); // Eliminar de la lista
            historial.push("Eliminado: " + nombre); // Guardar en Pila
            cantidadActual--;
            guardarEnArchivo();
        }
    }

    public String deshacerAccion() {
        if (!historial.estaVacia()) {
            return historial.pop();
            // Aquí podrías implementar la lógica para restaurar el objeto
        }
        return "Nada por deshacer";
    }

    // Método necesario para tu JTable (HistorialObjetos)
    // Como ListasSimples no es compatible directo con JTable, 
    // creamos un método temporal que devuelva un array o imprima
    public ListasSimples getMochila() {
        return mochila;
    }
    
    public void guardarEnArchivo() {
        // Usamos try-with-resources para cerrar el archivo automáticamente
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("Recursos/inventario.txt"))) {
            
            // 1. Obtenemos la cabeza de la lista (Asegúrate de que 'cabeza' sea public en ListasSimples)
            NodoLista actual = mochila.cabeza; 
            
            while (actual != null) {
                Objeto obj = actual.objeto;
                
                // Formato: ID;Nombre;Tipo;Descripcion;Prioridad(numérico)
                String linea = obj.getId() + ";" + 
                               obj.getNombre() + ";" + 
                               obj.getTipo() + ";" + 
                               obj.getDescripcion() + ";" + 
                               obj.getPrioridad();
                               
                bw.write(linea);
                bw.newLine();
                
                actual = actual.siguiente; // Avanzamos al siguiente nodo
            }
        } catch (IOException e) {
            System.err.println("Error al guardar inventario: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo() {
        File file = new File("Recursos/inventario.txt");
        if (!file.exists()) return;

        // Reiniciamos las estructuras para evitar duplicados al cargar
        this.mochila = new ListasSimples();
        this.indiceBusqueda = new ArbolBST();
        this.cantidadActual = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                
                // Validamos que la línea tenga los 5 datos necesarios
                if (d.length >= 5) { 
                    String id = d[0];
                    String nombre = d[1];
                    String tipo = d[2];
                    String desc = d[3];
                    int prioridad = Integer.parseInt(d[4]);
                    
                    // Traducimos el número de prioridad a texto para el constructor
                    String rareza = "Comun";
                    if (prioridad == 1) rareza = "Legendario";
                    else if (prioridad == 2) rareza = "Epico";
                    else if (prioridad == 3) rareza = "Raro";

                    // Creamos el objeto recuperado
                    Objeto obj = new Objeto(id, nombre, tipo, desc, rareza);

                    // --- IMPORTANTE: Insertamos en las estructuras ---
                    // No usamos 'agregarObjeto()' aquí para evitar que intente guardar de nuevo
                    mochila.insertar(obj);       // Lo mete a la lista para la tabla
                    indiceBusqueda.insertar(obj); // Lo mete al árbol para buscar
                    
                    cantidadActual++;
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar inventario: " + e.getMessage());
        }
    }
}
