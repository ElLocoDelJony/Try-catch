import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Productos {

    public static class DatosInvalidosException extends Exception {
        public DatosInvalidosException(String mensaje) {
            super(mensaje);
        }
    }


    private String nombre;
    private double precio;
    private String codigo;

    public Productos(String nombre, double precio, String codigo){
        this.nombre = nombre;
        this.precio = precio;
        this.codigo = codigo;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getCodigo() { return codigo; }


    public static void main(String[] args){
        List<Productos> producto = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        do {
            try {
                System.out.println("\n=== MENÚ PRINCIPAL ===");
                System.out.println("1. Agregar Producto");
                System.out.println("2. Ver lista de Productos");
                System.out.println("0. Salir");
                System.out.print("Digite una opción: ");
                opcion = Integer.parseInt(sc.nextLine()); // puede lanzar NumberFormatException

                switch (opcion) {
                    case 1:
                        System.out.println("1. Producto Nacional (12% IVA)" +
                                "\n2. Producto Importado (5% impuestos)" +
                                "\n0. Regresar");
                        int opcionProducto = Integer.parseInt(sc.nextLine());

                        System.out.print("Digite el nombre del producto: ");
                        String nombre = sc.nextLine();

                        System.out.print("Digite el precio del producto: ");
                        double precio = Double.parseDouble(sc.nextLine()); // puede lanzar NumberFormatException

                        if (precio <= 0) {
                            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
                        }

                        if (opcionProducto == 1) {
                            precio += precio * 0.12;
                        } else if (opcionProducto == 2) {
                            precio += precio * 0.05;
                        }

                        System.out.print("Digite el código del producto: ");
                        String codigo = sc.nextLine();

                        producto.add(new Productos(nombre, precio, codigo));
                        System.out.println("Producto agregado correctamente.");
                        break;

                    case 2:
                        if (producto.isEmpty()) {
                            throw new DatosInvalidosException("La lista está vacía, no se puede mostrar.");
                        }
                        System.out.println("\n=== Lista de Productos ===");
                        for (Productos p : producto) {
                            System.out.println(p);
                        }
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido. " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (DatosInvalidosException e) {
                System.out.println("Error personalizado: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error general: " + e.getMessage());
            }
        } while (opcion != 0);
    }
}
