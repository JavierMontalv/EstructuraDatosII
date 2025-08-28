package archivos;

import java.io.*;
import java.util.Scanner;

public class GuardarNumeros {
    public static void main(String[] args) {
        System.out.println("Working dir = " + System.getProperty("user.dir"));

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del archivo: ");
        String nombre = sc.nextLine();

        try (PrintWriter pw = new PrintWriter(new FileWriter(nombre))) {
            System.out.println("Ingrese números (−9999 para terminar):");
            while (true) {
                int num = sc.nextInt();
                if (num == -9999) break;
                pw.print(num + " ");
            }
            System.out.println("Números guardados en " + nombre);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
