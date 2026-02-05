/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author P3E005-L
 */

public class ListasSimples {

    NodoLista cabeza;

    public void insertar(Objeto o) {
        NodoLista nuevo = new NodoLista(o);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }
    
    // Método de Ordenamiento Burbuja para la lista de Objetos
    public void ordenar(int criterio) {
        // criterio: 1=Nombre, 2=ID, 3=Tipo, 4=Rareza
        if (cabeza == null || cabeza.siguiente == null) return;

        boolean huboCambio;
        do {
            huboCambio = false;
            NodoLista actual = cabeza;
            NodoLista siguiente = cabeza.siguiente;

            while (siguiente != null) {
                boolean cambiar = false;

                // Comparaciones según lo que hayas elegido en el ComboBox
                switch (criterio) {
                    case 1: // Nombre (String)
                        if (actual.objeto.getNombre().compareToIgnoreCase(siguiente.objeto.getNombre()) > 0) {
                            cambiar = true;
                        }
                        break;
                    case 2: // ID (String) - Asumiendo que ID es texto, si es número usa lógica de int
                         if (actual.objeto.getId().compareToIgnoreCase(siguiente.objeto.getId()) > 0) {
                            cambiar = true;
                        }
                        break;
                    case 3: // Tipo (String)
                        if (actual.objeto.getTipo().compareToIgnoreCase(siguiente.objeto.getTipo()) > 0) {
                            cambiar = true;
                        }
                        break;
                    case 4: // Rareza (int prioridad: 1=Legendario ... 4=Común)
                        // Esto los ordenará para que salgan primero los Legendarios (1)
                        if (actual.objeto.getPrioridad() > siguiente.objeto.getPrioridad()) {
                            cambiar = true;
                        }
                        break;
                }

                // Intercambio de datos si es necesario
                if (cambiar) {
                    Objeto temp = actual.objeto;
                    actual.objeto = siguiente.objeto;
                    siguiente.objeto = temp;
                    huboCambio = true;
                }

                actual = siguiente;
                siguiente = siguiente.siguiente;
            }
        } while (huboCambio);
    }

    public void eliminar(String nombre) {
        NodoLista actual = cabeza;
        NodoLista anterior = null;

        while (actual != null) {
            if (actual.objeto.nombre.equals(nombre)) {
                if (anterior == null) cabeza = actual.siguiente;
                else anterior.siguiente = actual.siguiente;
                return;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
    }

    public void recorrer() {
        NodoLista actual = cabeza;
        System.out.println("Inventario:");
        while (actual != null) {
            System.out.println("- " + actual.objeto);
            actual = actual.siguiente;
        }
    }
}
