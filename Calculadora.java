import  java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        do {
            System.out.print("Ingrese primer número: ");
            double a = sc.nextDouble();

            System.out.print("Operación (+ - * /): ");
            char op = sc.next().charAt(0);

            System.out.print("Ingrese segundo número: ");
            double b = sc.nextDouble();

            

            if (op == '+') {
                System.out.println("Resultado: " + (a + b));
            } else 

            if (op == '-') 
            {
                System.out.println("Resultado: " + (a - b));
            } else 
            if (op == '*') {
                System.out.println("Resultado: " + (a * b));
            } else 
            if (op == '/') {
                if (b != 0) {
                    System.out.println("Resultado: " + (a / b));
                } else {
                    System.out.println("Error: División por cero.");
                }
            } else {
                System.out.println("Operación inválida.");
            }

            System.out.print("¿Desea realizar otra operación? (s/n): ");
            continuar = sc.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        System.out.println("¡Gracias por usar la calculadora!");
        sc.close();
    }
}