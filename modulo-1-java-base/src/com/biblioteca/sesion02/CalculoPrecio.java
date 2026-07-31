package com.biblioteca.sesion02;

public class CalculoPrecio {

    public static void main(String[] args) {
        // Datos del libro y del préstamo
        String tituloLibro = "El Nombre del Viento";
        double precioBaseAlquiler = 10.00; // Tarifa estándar
        
        // Opciones de tipoUsuario: "ESTUDIANTE", "ADULTO_MAYOR", "REGULAR"
        String tipoUsuario = "ESTUDIANTE"; 
        int diasRetraso = 2; // Días de retraso en la devolución
        boolean esFinDeSemana = true;
        
        double porcentajeDescuento = 0.0;

        // 1. Evaluación de descuentos según el tipo de usuario (if / else if / else)
        if (tipoUsuario.equalsIgnoreCase("ESTUDIANTE")) {
            porcentajeDescuento = 0.20; // 20% descuento
        } else if (tipoUsuario.equalsIgnoreCase("ADULTO_MAYOR")) {
            porcentajeDescuento = 0.50; // 50% descuento
        } else if (tipoUsuario.equalsIgnoreCase("REGULAR")) {
            porcentajeDescuento = 0.0;  // Sin descuento
        } else {
            System.out.println("Categoría no identificada. Se aplica tarifa estándar.");
        }

        // Regla especial: Descuento adicional si es fin de semana Y es estudiante
        if (esFinDeSemana && tipoUsuario.equalsIgnoreCase("ESTUDIANTE")) {
            porcentajeDescuento += 0.05; // 5% extra
        }

        // 2. Cálculo del precio con descuento
        double descuentoAplicado = precioBaseAlquiler * porcentajeDescuento;
        double precioFinal = precioBaseAlquiler - descuentoAplicado;

        // 3. Cálculo de penalización por mora usando switch
        double multaPorDia = 1.50;
        double multaTotal = 0.0;

        switch (diasRetraso) {
            case 0:
                System.out.println("Devolución a tiempo. ¡Sin multas!");
                break;
            case 1:
            case 2:
            case 3:
                multaTotal = diasRetraso * multaPorDia;
                System.out.println("Devolución con retraso leve (" + diasRetraso + " días).");
                break;
            default:
                // Más de 3 días de mora
                multaTotal = (diasRetraso * multaPorDia) + 5.00; // Recargo extra
                System.out.println("Devolución con mora grave (" + diasRetraso + " días). Recargo aplicado.");
                break;
        }

        // 4. Resumen de resultados
        double totalAPagar = precioFinal + multaTotal;

        System.out.println("\n==========================================");
        System.out.println("   RESUMEN DE LIQUIDACIÓN DE PRÉSTAMO");
        System.out.println("==========================================");
        System.out.println("Libro: " + tituloLibro);
        System.out.println("Tipo de Usuario: " + tipoUsuario);
        System.out.println("Precio Base: $" + precioBaseAlquiler);
        System.out.println("Descuento Aplicado: -$" + descuentoAplicado + " (" + (porcentajeDescuento * 100) + "%)");
        System.out.println("Multa por Retraso: +$" + multaTotal);
        System.out.println("------------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + totalAPagar);
        System.out.println("==========================================");
    }
}