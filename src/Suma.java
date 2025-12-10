import java.util.Scanner;

public class Suma {

    public static void main(String[] args) {
        MuestraPares();
    }

    private static void Suma() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el primer número:");
        int numero1 = teclado.nextInt();

        System.out.println("Introduce el segundo número:");
        int numero2 = teclado.nextInt();

        System.out.println("El resultado de la suma es: " + (numero1+ numero2));
    }

    private static void MuestraPares(){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce un número");
        int numero = teclado.nextInt();
        int suma = 0;

        for(int i= 0; i<=numero; i = i+2){
            System.out.println(i);
            suma = suma + i;
        }
        System.out.println("El resultado de la suma es: " + suma);
    }
}
