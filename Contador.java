import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        do {
            System.out.print("Ingrese una palabra (solo letras minúsculas): ");
            String palabra = sc.nextLine();

            int vocales = 0;
            int consonantes = 0;

            for (char c : palabra.toCharArray()) {
                if ("aeiou".indexOf(c) != -1) {
                    vocales++;
                } else if (c >= 'a' && c <= 'z') {
                    consonantes++;
                }
            }

            System.out.println("Vocales: " + vocales);
            System.out.println("Consonantes: " + consonantes);

            // Preguntar si desea continuar
            System.out.print("¿Desea ingresar otra palabra? (s/n): ");
            continuar = sc.next().charAt(0);
            sc.nextLine(); // limpiar el buffer

        } while (continuar == 's' || continuar == 'S');

        System.out.println("¡Gracias por usar el programa!");
        sc.close();
    }
}


