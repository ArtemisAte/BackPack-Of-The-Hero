/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.io.*; // Necesario para leer y guardar archivos

/**
 *
 * @author Gerson Mtt
 */
public class ListaPersonajes {
    // Usamos static para poder acceder desde cualquier ventana sin pasar la instancia
    public static NodoPersonaje cabeza = null;
    
    // Ruta del archivo donde se guardarán los datos
    private static final String ARCHIVO = "Recursos/personajes.txt";
    
    public static void agregar(Personaje p) {
        NodoPersonaje nuevo = new NodoPersonaje(p);
        
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoPersonaje actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        guardarEnArchivo();
    }
    
    // Método de Ordenamiento Burbuja para Lista Enlazada
    public static void ordenar(int criterio) {
        // criterio: 1=Nombre, 2=ID, 3=Nivel, 4=Fuerza
        if (cabeza == null || cabeza.siguiente == null) return;
        
        boolean huboCambio;
        do {
            huboCambio = false;
            NodoPersonaje actual = cabeza;
            NodoPersonaje siguiente = cabeza.siguiente;
            
            while (siguiente != null) {
                boolean cambiar = false;
                
                // Lógica de comparación según el criterio seleccionado
                switch (criterio) {
                    case 1: // Nombre (String)
                        if (actual.personaje.getNombre().compareToIgnoreCase(siguiente.personaje.getNombre()) > 0) {
                            cambiar = true;
                        }
                        break;
                    case 2: // ID (String)
                        if (actual.personaje.getId().compareToIgnoreCase(siguiente.personaje.getId()) > 0) {
                            cambiar = true;
                        }
                        break;
                    case 3: // Nivel (int)
                        if (actual.personaje.getNivel() < siguiente.personaje.getNivel()) { // Mayor a menor
                            cambiar = true;
                        }
                        break;
                    case 4: // Fuerza (int)
                        if (actual.personaje.getFuerza() < siguiente.personaje.getFuerza()) { // Mayor a menor
                            cambiar = true;
                        }
                        break;
                }
                
                // Si hay que cambiar, intercambiamos SOLO los datos (el personaje), no los nodos completos
                if (cambiar) {
                    Personaje temp = actual.personaje;
                    actual.personaje = siguiente.personaje;
                    siguiente.personaje = temp;
                    huboCambio = true;
                }
                
                actual = siguiente;
                siguiente = siguiente.siguiente;
            }
        } while (huboCambio);
        guardarEnArchivo();
    }
    
    // Método para eliminar por índice (necesario para tu botón de eliminar)
    public static void eliminar(int indice) {
        if (cabeza == null || indice < 0) return;
        
        if (indice == 0) {
            cabeza = cabeza.siguiente;
        } else {
            NodoPersonaje actual = cabeza;
            for (int i = 0; actual != null && i < indice - 1; i++) {
                actual = actual.siguiente;
            }
            if (actual == null || actual.siguiente == null) return;
            actual.siguiente = actual.siguiente.siguiente;
        }
        // ¡IMPORTANTE! Guardamos los cambios al eliminar
        guardarEnArchivo();
    }
    
    public static void guardarEnArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            NodoPersonaje actual = cabeza;
            while (actual != null) {
                Personaje p = actual.personaje;
                // Guardamos: Nombre;ID;Fuerza;Poder;Nivel
                String linea = p.getNombre() + ";" + p.getId() + ";" + 
                               p.getFuerza() + ";" + p.getPoder() + ";" + p.getNivel();
                bw.write(linea);
                bw.newLine();
                actual = actual.siguiente;
            }
        } catch (IOException e) {
            System.err.println("Error al guardar personajes: " + e.getMessage());
        }
    }
    
    public static void cargarDesdeArchivo() {
        File file = new File(ARCHIVO);
        if (!file.exists()) return; // Si no existe el archivo, no hacemos nada

        // Limpiamos la lista actual para evitar duplicados al recargar
        cabeza = null; 

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 5) { // Validamos que tenga los 5 datos
                    String nombre = datos[0];
                    String id = datos[1];
                    int fuerza = Integer.parseInt(datos[2]);
                    String poder = datos[3];
                    int nivel = Integer.parseInt(datos[4]);

                    // Creamos el personaje y lo agregamos manualmente a la lista
                    // (No usamos el método 'agregar' aquí para evitar bucle infinito de guardado)
                    Personaje p = new Personaje(nombre, id, fuerza, poder, nivel);
                    NodoPersonaje nuevo = new NodoPersonaje(p);
                    
                    if (cabeza == null) {
                        cabeza = nuevo;
                    } else {
                        NodoPersonaje actual = cabeza;
                        while (actual.siguiente != null) {
                            actual = actual.siguiente;
                        }
                        actual.siguiente = nuevo;
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al cargar personajes: " + e.getMessage());
        }
    }
    
    // Método para obtener un personaje por índice (útil para la tabla)
    public static Personaje obtener(int indice) {
        NodoPersonaje actual = cabeza;
        int contador = 0;
        while (actual != null) {
            if (contador == indice) return actual.personaje;
            contador++;
            actual = actual.siguiente;
        }
        return null;
    }
    
    // Método auxiliar para saber cuántos hay
    public static int tamanio() {
        int cont = 0;
        NodoPersonaje actual = cabeza;
        while (actual != null) {
            cont++;
            actual = actual.siguiente;
        }
        return cont;
    }
}
