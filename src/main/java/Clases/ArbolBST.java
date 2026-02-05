/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author P3E005-L
 */
public class ArbolBST {

    private NodoBST raiz;

    public void insertar(Objeto o) {
        raiz = insertarRec(raiz, o);
    }

    private NodoBST insertarRec(NodoBST nodo, Objeto o) {
        if (nodo == null) return new NodoBST(o);

        if (o.nombre.compareTo(nodo.objeto.nombre) < 0)
            nodo.izquierda = insertarRec(nodo.izquierda, o);
        else
            nodo.derecha = insertarRec(nodo.derecha, o);

        return nodo;
    }

    public Objeto buscar(String nombre) {
        return buscarRec(raiz, nombre);
    }

    private Objeto buscarRec(NodoBST nodo, String nombre) {
        if (nodo == null) return null;

        if (nombre.equals(nodo.objeto.nombre)) return nodo.objeto;

        if (nombre.compareTo(nodo.objeto.nombre) < 0)
            return buscarRec(nodo.izquierda, nombre);
        else
            return buscarRec(nodo.derecha, nombre);
    }
}

