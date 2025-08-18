import java.util.Scanner;

public class Invertir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        do {
            System.out.print("Ingrese un texto: ");
            String texto = sc.nextLine();

            String invertido = new StringBuilder(texto).reverse().toString();

            System.out.println("Invertido: " + invertido);

            // Preguntar si desea continuar
            System.out.print("¿Desea invertir otro texto? (s/n): ");
            continuar = sc.next().charAt(0);
            sc.nextLine(); // limpiar el buffer

        } while (continuar == 's' || continuar == 'S');

        System.out.println("¡Gracias por usar el programa!");
        sc.close();
    }
}
