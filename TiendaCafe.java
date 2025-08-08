public class TiendaCafe {
    public static void main(String[] args) {
        Cafe cafe1 = new Cafe("Café de Nariño", "Nariño", 30000, 10);
        Cafe cafe2 = new Cafe("Café de Antioquia", "Antioquia", 28000, 8);
        Cafe cafe3 = new Cafe("Café del Huila", "Huila", 32000, 12);

        cafe1.mostrarInformacion();
        System.out.println("Precio total: $" + cafe1.calcularPrecioTotal() + " COP\n");

        cafe2.mostrarInformacion();
        System.out.println("Precio total: $" + cafe2.calcularPrecioTotal() + " COP\n");

        cafe3.mostrarInformacion();
        System.out.println("Precio total: $" + cafe3.calcularPrecioTotal() + " COP\n");

        cafe1.actualizarCantidad(15);
        System.out.println("Información actualizada de café1:");
        cafe1.mostrarInformacion();
    }
}
