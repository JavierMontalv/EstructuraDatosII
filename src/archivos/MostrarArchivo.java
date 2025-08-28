package archivos;

import java.io.*;
import java.util.Scanner;

public class MostrarArchivo {
    public static void main(String[] args) {
        System.out.println("Working dir = " + System.getProperty("user.dir"));

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del archivo: ");
        String nombre = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(nombre))) {
            String linea;
            System.out.println("Contenido del archivo:");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
