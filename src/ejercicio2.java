import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite una opcion del menu del restaurante ");
        System.out.println("1. SECO DE POLLO ");
        System.out.println("2. LOCRO DE PAPAS ");
        System.out.println("3. ARROZ CON HUEVO ");
        System.out.println("0. SALIR DEL MENU");


        try{
            int opcion = sc.nextInt();
            switch (opcion){
                case 1-> System.out.println("SALE SECO DE POLLO");
                case 2-> System.out.println("SALE LOCRO DE PAPAS");
                case 3-> System.out.println("SALE ARROZ CON HUEVO");
                case 0->
                    System.out.println("SALIENDO DEL MENU");
                default -> System.out.println("La opcion no esta en el menu");
            }
        } catch (InputMismatchException e){
            System.out.println("La opcion no es valida");
        }
    }
}
