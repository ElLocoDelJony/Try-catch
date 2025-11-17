import java.util.Scanner;

public class Estudiante {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Ingrese un nombre: ");
            String nombre = sc.nextLine();

            System.out.println("Ingrese su edad: ");
            int edad = sc.nextInt();
            if(nombre == null || nombre.trim().isEmpty() ) {
                throw new IllegalArgumentException("Campo vacio");
            }if(edad == 0 || edad >120){
                throw new IllegalArgumentException("Numero no valido");
            }
            System.out.println("Nombre registrado: "+nombre +"\nEdad: "+edad);

        } catch (IllegalArgumentException e) {
            System.out.println("Error " +e.getMessage());
        }
    }
}
