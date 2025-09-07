package empaquetadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Empaquetadora con vectores (TDA) ===");
        System.out.print("Nombre del producto (ej: Dulce, Cerveza): ");
        String tipo = sc.nextLine().trim();
        if (tipo.isEmpty()) tipo = "Producto";

        System.out.print("Capacidad por paquete (ej: 10 para dulces, 6 para cervezas): ");
        int capacidad = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Cantidad total a ingresar: ");
        int total = Integer.parseInt(sc.nextLine().trim());

        Empaquetadora empaquetadora = new Empaquetadora(capacidad);

        for (int i = 1; i <= total; i++) {
            System.out.print("Ingresar nombre identificador para " + tipo + " #" + i + " (enter para usar defecto): ");
            String nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) nombre = tipo + " #" + i;
            Producto p = new Producto(nombre);
            empaquetadora.recibirProducto(p);
        }

        System.out.println();
        System.out.println("Total paquetes producidos: " + empaquetadora.getPaquetesProducidos());
        System.out.println("Productos sobrantes en bandeja: " + empaquetadora.getCantidadEnBandeja());
        sc.close();
    }
}
