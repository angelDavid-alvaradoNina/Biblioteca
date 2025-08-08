/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author ANGEL
 */
public class Revista {
    private String nombre;
    private int numero;

    public Revista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    @Override
    public String toString() {
        return nombre + " - N° " + numero;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Revista)) return false;
        Revista otra = (Revista) obj;
        return nombre.equalsIgnoreCase(otra.nombre) && numero == otra.numero;
    }
}

