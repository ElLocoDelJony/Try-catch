import java.util.InputMismatchException;
import java.util.Scanner;

public class Try_cathc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        try{
            System.out.println("Ingrese el precio del producto: ");
            double precio = sc.nextDouble();
            double producto = (precio * 0.15) + precio;
            System.out.println("El numero del producto es: "+producto);
        } catch (InputMismatchException e){
            System.out.println("Error: Debe ingresar un numero");
        }
    }
}



