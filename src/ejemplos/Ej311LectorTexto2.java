package ejemplos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Stream;

public class Ej311LectorTexto2 {
    public static void main(String[] args) {

        Path p = Path.of("res/palabras.txt");
        try (var lector = new Scanner(p);) {
            while (lector.hasNextLine())
                System.out.println(lector.nextLine());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Stream<String> lineas = Files.lines(p)) {
            lineas.forEach(System.out::println);
            Files.readAllLines(Path.of("res/palabras.txt")).forEach(System.out::println);
        } catch (IOException e) {}

    }
}