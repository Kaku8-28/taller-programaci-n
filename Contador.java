import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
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
        sc.close();
    }
}

