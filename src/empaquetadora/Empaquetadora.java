package empaquetadora;

public class Empaquetadora {
    private int capacidadPaquete;
    private Producto[] bandeja;
    private int indice;  // cantidad actual en bandeja
    private int paquetesProducidos;

    public Empaquetadora(int capacidadPaquete) {
        if (capacidadPaquete <= 0) throw new IllegalArgumentException("La capacidad debe ser > 0");
        this.capacidadPaquete = capacidadPaquete;
        this.bandeja = new Producto[capacidadPaquete];
        this.indice = 0;
        this.paquetesProducidos = 0;
    }

    public void recibirProducto(Producto p) {
        if (p == null) throw new IllegalArgumentException("Producto no puede ser null");
        bandeja[indice++] = p;
        System.out.println("Se agregó: " + p.getNombre() + " (" + indice + "/" + capacidadPaquete + ")");

        if (indice == capacidadPaquete) {
            empaquetar();
        }
    }

    private void empaquetar() {
        paquetesProducidos++;
        System.out.print("✅ Paquete #" + paquetesProducidos + " completado con: ");
        for (int i = 0; i < indice; i++) {
            System.out.print(bandeja[i] + (i < indice - 1 ? ", " : ""));
        }
        System.out.println();

        // Reiniciar bandeja
        this.bandeja = new Producto[capacidadPaquete];
        this.indice = 0;
    }

    public int getPaquetesProducidos() {
        return paquetesProducidos;
    }

    public int getCantidadEnBandeja() {
        return indice;
    }
}
