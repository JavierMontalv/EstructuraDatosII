package archivos;

import java.io.*;
import java.util.Scanner;

public class NumeroMayor {
    public static void main(String[] args) {
        System.out.println("Working dir = " + System.getProperty("user.dir"));

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del archivo: ");
        String nombre = sc.nextLine();

        try (Scanner fileScanner = new Scanner(new File(nombre))) {
            if (!fileScanner.hasNextInt()) {
                System.out.println("Archivo vacío o inválido.");
                return;
            }

            System.out.print("La lista es ");
            int mayor = fileScanner.nextInt();
            System.out.print(mayor + " ");

            while (fileScanner.hasNextInt()) {
                int num = fileScanner.nextInt();
                System.out.print(num + " ");
                if (num > mayor) mayor = num;
            }

            System.out.println("\nEl número más grande de la lista es: " + mayor);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
