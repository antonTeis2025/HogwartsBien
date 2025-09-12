package ejemplos;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class    Ej312EscritorTexto2 {
    public static void main(String[] args) {
        try (PrintWriter escritor = new PrintWriter("res/numeros.txt")) {
            for (int i = 1; i <=10; i++) {
                escritor.append("Línea número  "+ i +"/n");
            }
            System.out.append("Escritura realizada.");
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }
}

