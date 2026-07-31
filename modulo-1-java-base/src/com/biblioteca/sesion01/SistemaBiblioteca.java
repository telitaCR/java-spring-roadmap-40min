package com.biblioteca.sesion01;
public class SistemaBiblioteca {

    public static void main(String[] args) {
        // 1. Declaración e inicialización de variables sobre el primer libro
        String titulo = "El Nombre del Viento";
        String autor = "Patrick Rothfuss";
        int anioPublicacion = 2007;
        double precioAlquiler = 3.50;
        boolean estaDisponible = true;
        char clasificacion = 'A'; // 'A' para Todo Público
        
        // Reto práctico: variables adicionales
        int numeroPaginas = 880;
        String codigoISBN = "978-8401337208";

        // 2. Salida de datos por consola
        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTIÓN DE BIBLIOTECA     ");
        System.out.println("========================================");
        System.out.println("Ficha Técnica del Libro #1:");
        System.out.println("----------------------------------------");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de Publicación: " + anioPublicacion);
        System.out.println("Páginas: " + numeroPaginas);
        System.out.println("Código ISBN: " + codigoISBN);
        System.out.println("Precio de Alquiler por día: $" + precioAlquiler);
        System.out.println("¿Disponible para préstamo?: " + estaDisponible);
        System.out.println("Clasificación: " + clasificacion);
        System.out.println("----------------------------------------\n");

        // 3. Declaración de un segundo libro
        String titulo2 = "Cien Años de Soledad";
        String autor2 = "Gabriel García Márquez";
        int anioPublicacion2 = 1967;
        double precioAlquiler2 = 4.00;
        boolean estaDisponible2 = false;

        System.out.println("Ficha Técnica del Libro #2:");
        System.out.println("----------------------------------------");
        System.out.println("Título: " + titulo2);
        System.out.println("Autor: " + autor2);
        System.out.println("Año de Publicación: " + anioPublicacion2);
        System.out.println("Precio de Alquiler por día: $" + precioAlquiler2);
        System.out.println("¿Disponible para préstamo?: " + estaDisponible2);
        System.out.println("========================================");
    }
}