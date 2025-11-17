import java.util.Scanner;

public class Pago {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Digite el monto a pagar: ");
            double pago = sc.nextDouble();

            if(pago < 0){
                throw new PagoInvalidoException("El pago no puede ser negativo");
            }
            if(pago == 0){
                throw new PagoInvalidoException("El pago no puede ser de 0");
            }
            if(pago > 5000){
                throw new PagoInvalidoException("El pago no puede ser mayor a 5000");
            }

            System.out.println("Pago registrado exitosamente: $" + pago);

        }catch (PagoInvalidoException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Clase con excepcion
class PagoInvalidoException extends Exception {
    public PagoInvalidoException(String mensaje){
        super(mensaje);
    }
}
