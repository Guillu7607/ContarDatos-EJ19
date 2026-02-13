import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ContarDatos {
    public static void main(String[] args) {
        try {
            File archivo = new File("Datos.txt");
            Scanner scanner = new Scanner(archivo);

            int contador = 0;
            while (scanner.hasNextLine()) {
                scanner.nextLine();
                contador++;
            }

            System.out.println("El archivo tiene " + contador + " líneas.");
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }
    }
}
