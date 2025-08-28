package archivos;

import java.io.*;

public class CopiarArchivo {
    public static void main(String[] args) {
        System.out.println("Working dir = " + System.getProperty("user.dir"));

        try (FileInputStream origen = new FileInputStream("message.dat");
             FileOutputStream destino = new FileOutputStream("new.dat")) {

            int c;
            while ((c = origen.read()) != -1) {
                destino.write(c);
            }
            System.out.println("Archivo copiado correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
