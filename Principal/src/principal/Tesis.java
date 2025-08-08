/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author ANGEL
 */
public class Tesis {
    private String titulo;
    private String autor;

    public Tesis(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Tesis: " + titulo + " - Autor: " + autor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tesis)) return false;
        Tesis otra = (Tesis) obj;
        return titulo.equalsIgnoreCase(otra.titulo) && autor.equalsIgnoreCase(otra.autor);
    }
}


