import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Producto {
    private String nombre;
    private double precio;

    // Constructor con validaciones
    public Producto(String nombre, double precio) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }

    // Método principal con menú
    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            try {
                System.out.println("\n=== MENÚ PRINCIPAL ===");
                System.out.println("1. Registrar Producto");
                System.out.println("2. Ver lista de Productos");
                System.out.println("0. Salir");
                System.out.print("Digite una opción: ");
                opcion = Integer.parseInt(sc.nextLine()); // puede lanzar NumberFormatException

                switch (opcion) {
                    case 1:
                        System.out.print("Digite el nombre del producto: ");
                        String nombre = sc.nextLine();

                        System.out.print("Digite el precio del producto: ");
                        double precio = Double.parseDouble(sc.nextLine()); // puede lanzar NumberFormatException

                        Producto nuevo = new Producto(nombre, precio); // validaciones en constructor
                        productos.add(nuevo);
                        System.out.println("Producto registrado correctamente.");
                        break;

                    case 2:
                        if (productos.isEmpty()) {
                            System.out.println("La lista está vacía, no hay productos registrados.");
                        } else {
                            System.out.println("\n=== Lista de Productos ===");
                            for (Producto p : productos) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while (opcion != 0);
    }
}
