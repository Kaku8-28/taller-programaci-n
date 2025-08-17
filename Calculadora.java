import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese primer número: ");
        double a = sc.nextDouble();
        
        System.out.print("Operación (+ - * /): ");
        char op = sc.next().charAt(0);
        
        System.out.print("Ingrese segundo número: ");
        double b = sc.nextDouble();
        

        double resultado = 0;
        boolean operacionValida = true;

        switch (op) {
            case '+':
                resultado = a + b;
                break;
            case '-':
                resultado = a - b;
                break;
            case '*':
                resultado = a * b;
                break;
            case '/':
                if (b != 0) {
                    resultado = a / b;
                } else {
                    System.out.println("Error: División por cero.");
                    operacionValida = false;
                }
                break;
            default:
                System.out.println("Operación inválida. Debe ser +, -, * o /.");
                operacionValida = false;
                break;
        }

        if (operacionValida) {
            System.out.println("Resultado: " + resultado);
        }
        
        sc.close();
    }
}
