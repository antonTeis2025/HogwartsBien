package ejemplos;

    import java.io.IOException;
    import java.nio.file.Files;
    import java.nio.file.Paths;
    import java.util.stream.Stream;

    public class Ej321LectorTexto3 {
        public static void main(String[] args) {
                try (Stream<String> file = Files.lines(Paths.get("res/lineas.txt"))) {

                    file.forEach(linea -> System.out.println(linea));

                } catch (IOException e) {
                    System.out.println("No se ha podido abrir el fichero.");
                }

        }
    }
