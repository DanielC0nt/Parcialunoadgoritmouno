import java.util.Scanner;

public class LiquidacionTanqueo {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        // DECLARACIÓN DE VARIABLES
        String operador;
        char tipoCombustible;
        double galones;
        double precioGalon;
        double subtotal;
        double iva;
        double total;
        double promedioConIva;
        final double PORCENTAJE_IVA = 0.19;

        // ENTRADA DE DATOS
        System.out.print("Nombre del operador: ");
        operador = lector.nextLine();

        System.out.print("Tipo de combustible (C/E/A): ");
        tipoCombustible = lector.next().charAt(0);

        System.out.print("Cantidad de galones tanqueados: ");
        galones = lector.nextDouble();

        System.out.print("Precio por galón (COP): ");
        precioGalon = lector.nextDouble();

        // PROCESO
        subtotal = galones * precioGalon;
        iva = subtotal * PORCENTAJE_IVA;
        total = subtotal + iva;
        promedioConIva = total / galones;

        // SALIDA
        System.out.print("\n--- RECIBO TANQUEO AGROCASANARE ---\n");
        System.out.print("Operador: " + operador + "\n");
        System.out.print("Combustible: " + tipoCombustible + "\n");
        System.out.print("Galones: " + galones + "\n");
        System.out.print("Precio por galón: $" + precioGalon + "\n");
        System.out.print("Subtotal: $" + subtotal + "\n");
        System.out.print("IVA 19%: $" + iva + "\n");
        System.out.print("Total a pagar: $" + total + "\n");
        System.out.print("Promedio por galón con IVA: $" + promedioConIva + "\n");
        System.out.print("________________________________________\n");

        lector.close();
    }
}