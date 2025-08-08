/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author ANGEL
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Biblioteca<T> {
    private List<T> coleccion;

    public Biblioteca(boolean usarArrayList) {
        if (usarArrayList) {
            coleccion = new ArrayList<>();
        } else {
            coleccion = new LinkedList<>();
        }
    }

    public void agregar(T elemento) {
        coleccion.add(elemento);
    }

    public void eliminar(T elemento) {
        coleccion.remove(elemento);
    }

    public boolean buscar(T elemento) {
        return coleccion.contains(elemento);
    }

    public void mostrar() {
        for (T e : coleccion) {
            System.out.println(e);
        }
    }

    public List<T> obtenerColeccion() {
        return coleccion;
    }

    public static <E> void imprimirElementos(List<E> elementos) {
        for (E e : elementos) {
            System.out.println(e);
        }
    }
}

