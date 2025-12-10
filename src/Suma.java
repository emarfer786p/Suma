import java.util.Scanner;

public class Suma {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el primer número:");
        int numero1 = teclado.nextInt();

        System.out.println("Introduce el segundo número:");
        int numero2 = teclado.nextInt();

        System.out.println("El resultado de la suma es: " + (numero1 + numero2));
    }
}
