/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principal;

/**
 *
 * @author ANGEL
 */
import java.util.Scanner;
public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Biblioteca<Libro> bibliotecaLibros = new Biblioteca<>(true);
        Biblioteca<Revista> bibliotecaRevistas = new Biblioteca<>(false);
        Biblioteca<DVD> bibliotecaDVDs = new Biblioteca<>(true);
        Biblioteca<Tesis> bibliotecaTesis = new Biblioteca<>(false);

        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- Menú Biblioteca ---");
            System.out.println("1. Agregar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Buscar elemento");
            System.out.println("4. Mostrar elementos");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Tipo: 1=Libro, 2=Revista, 3=DVD, 4=Tesis");
                    int tipoAgregar = sc.nextInt();
                    sc.nextLine();
                    if (tipoAgregar == 1) {
                        System.out.print("Título: ");
                        String t = sc.nextLine();
                        System.out.print("Autor: ");
                        String a = sc.nextLine();
                        bibliotecaLibros.agregar(new Libro(t, a));
                    } else if (tipoAgregar == 2) {
                        System.out.print("Nombre: ");
                        String n = sc.nextLine();
                        System.out.print("Número: ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        bibliotecaRevistas.agregar(new Revista(n, num));
                    } else if (tipoAgregar == 3) {
                        System.out.print("Título: ");
                        String td = sc.nextLine();
                        System.out.print("Director: ");
                        String dir = sc.nextLine();
                        bibliotecaDVDs.agregar(new DVD(td, dir));
                    } else if (tipoAgregar == 4) {
                        System.out.print("Título: ");
                        String tt = sc.nextLine();
                        System.out.print("Autor: ");
                        String at = sc.nextLine();
                        bibliotecaTesis.agregar(new Tesis(tt, at));
                    }
                    break;

                case 2:
                    System.out.println("Tipo: 1=Libro, 2=Revista, 3=DVD, 4=Tesis");
                    int tipoEliminar = sc.nextInt();
                    sc.nextLine();
                    if (tipoEliminar == 1) {
                        System.out.print("Título: ");
                        String t = sc.nextLine();
                        System.out.print("Autor: ");
                        String a = sc.nextLine();
                        bibliotecaLibros.eliminar(new Libro(t, a));
                    } else if (tipoEliminar == 2) {
                        System.out.print("Nombre: ");
                        String n = sc.nextLine();
                        System.out.print("Número: ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        bibliotecaRevistas.eliminar(new Revista(n, num));
                    } else if (tipoEliminar == 3) {
                        System.out.print("Título: ");
                        String td = sc.nextLine();
                        System.out.print("Director: ");
                        String dir = sc.nextLine();
                        bibliotecaDVDs.eliminar(new DVD(td, dir));
                    } else if (tipoEliminar == 4) {
                        System.out.print("Título: ");
                        String tt = sc.nextLine();
                        System.out.print("Autor: ");
                        String at = sc.nextLine();
                        bibliotecaTesis.eliminar(new Tesis(tt, at));
                    }
                    break;

                case 3:
                    System.out.println("Tipo: 1=Libro, 2=Revista, 3=DVD, 4=Tesis");
                    int tipoBuscar = sc.nextInt();
                    sc.nextLine();
                    boolean encontrado = false;
                    if (tipoBuscar == 1) {
                        System.out.print("Título: ");
                        String t = sc.nextLine();
                        System.out.print("Autor: ");
                        String a = sc.nextLine();
                        encontrado = bibliotecaLibros.buscar(new Libro(t, a));
                    } else if (tipoBuscar == 2) {
                        System.out.print("Nombre: ");
                        String n = sc.nextLine();
                        System.out.print("Número: ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        encontrado = bibliotecaRevistas.buscar(new Revista(n, num));
                    } else if (tipoBuscar == 3) {
                        System.out.print("Título: ");
                        String td = sc.nextLine();
                        System.out.print("Director: ");
                        String dir = sc.nextLine();
                        encontrado = bibliotecaDVDs.buscar(new DVD(td, dir));
                    } else if (tipoBuscar == 4) {
                        System.out.print("Título: ");
                        String tt = sc.nextLine();
                        System.out.print("Autor: ");
                        String at = sc.nextLine();
                        encontrado = bibliotecaTesis.buscar(new Tesis(tt, at));
                    }
                    System.out.println("Encontrado: " + encontrado);
                    break;

                case 4:
                    System.out.println("Tipo: 1=Libro, 2=Revista, 3=DVD, 4=Tesis");
                    int tipoMostrar = sc.nextInt();
                    sc.nextLine();
                    if (tipoMostrar == 1) bibliotecaLibros.mostrar();
                    else if (tipoMostrar == 2) bibliotecaRevistas.mostrar();
                    else if (tipoMostrar == 3) bibliotecaDVDs.mostrar();
                    else if (tipoMostrar == 4) bibliotecaTesis.mostrar();
                    break;

                case 5:
                    salir = true;
                    break;
            }
        }
        sc.close();
    }
}
