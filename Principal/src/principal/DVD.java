/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author ANGEL
 */
public class DVD {
    private String titulo;
    private String director;

    public DVD(String titulo, String director) {
        this.titulo = titulo;
        this.director = director;
    }

    @Override
    public String toString() {
        return titulo + " - Dirigido por " + director;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DVD)) return false;
        DVD otro = (DVD) obj;
        return titulo.equalsIgnoreCase(otro.titulo) && director.equalsIgnoreCase(otro.director);
    }
}
