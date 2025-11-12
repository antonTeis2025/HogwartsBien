package streams;

import streams.models.Continent;
import streams.models.Country;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import static streams.models.Countries.WORLD_COUNTRIES;

public class Main {
    public static void main(String[] args) {

        /* La clase Countries contiene un campo estático WORLD_COUNTRIES constante que nos proporciona una lista de países.
         Usaremos esta lista como fuente para generar un Stream y realizar las consultas.Escribe un
         método que mediante streams obtenga a partir de la lista WORLD_COUNTRIES los siguientes datos: */


        /* 1. Una lista de todos los países que estén en Europa. */

        WORLD_COUNTRIES.stream().
                filter(country -> country.getContinent().equals(Continent.EUROPE)).
                forEach(System.out::println);

        /* 2. La lista de países europeos ordenada según el orden natural. */
        WORLD_COUNTRIES.stream().
                filter(country -> country.getContinent().equals(Continent.EUROPE)).
                forEach(System.out::println);

        /* 3. Lista de países de América ordenados por el nombre del país. */
        WORLD_COUNTRIES.stream().
                filter(country -> country.getContinent().equals(Continent.AMERICAS)).
                sorted().
                forEach(System.out::println);
        /* 4. Lista de países de Europa ordenados de mayor a menor superficie. */      // INTERESANTE
        // Comparator<Country> comparator = Comparator.comparing()

        /* 5. Lista de nombres de todos los países ordenada alfabéticamente. */
        WORLD_COUNTRIES.stream().
                sorted(Comparator.comparing(Country::getName)).
                forEach(System.out::println);
        ;
        /* 6. Mapa de nombres países (lista) clasificados por continente. */
        Map<Continent, List<Country>> paisesXContinente = WORLD_COUNTRIES.stream().
                collect(Collectors.groupingBy(Country::getContinent));
        paisesXContinente.forEach(((continent, countries) ->
                System.out.println("Contiente: " + continent + ": " + countries)));

        /* 7. Lista de países cuya superficie es conocida. */
        System.out.println("Paises con superficie conocida");
        WORLD_COUNTRIES.stream()
                .filter(country -> country.getSurface()
                .isPresent())
                .forEach(System.out::println);
        /* 8. Lista de países cuya superficie no es conocida. */
        System.out.println("---- Paises sin superficie conocida -----");
        WORLD_COUNTRIES.stream()
                .filter(country -> country.getSurface().isEmpty())
                .forEach(System.out::println);
        /* 9. Lista de países que no están en Europa. */
        System.out.println("---- Paises q no son de europa -----");

        WORLD_COUNTRIES.stream()
                .filter(country -> !country.getContinent().equals(Continent.EUROPE))
                .forEach(System.out::println);
        /* 10. Lista de países ordenados de manera natural. */
        System.out.println("---- Paises lista natural -----");

        List<Country> listaPaisesNatural = WORLD_COUNTRIES.stream().toList();
        for (Country c: listaPaisesNatural) {
            System.out.println(c);
        }
        /* 11. El país más poblado del mundo. */
        System.out.println("---- Pais mas poblado -----");
        Optional<Country> masPoblado = WORLD_COUNTRIES.stream()
                .max(Comparator.comparing(Country::getPopulation));
        System.out.println(masPoblado);
        /* 12. El país menos poblado del mundo. */
        System.out.println("---- Pais menos poblado -----");
        Optional<Country> menosPoblado = WORLD_COUNTRIES.stream()
                .min(Comparator.comparing(Country::getPopulation));
        System.out.println(menosPoblado);
        /* 13. El país que más y el país que menos habitantes tiene del mundo. */

        /* 14. Los países con mas y con menos población de cada continente. */
        System.out.println("---- Paises con mas y menos poblacion de cada pais -----");

        for (Continent c: Continent.values()) {
            System.out.println(c + ": ");
            Optional<Country> masP = WORLD_COUNTRIES.stream()
                    .filter(country -> country.getContinent().equals(c))
                    .max(Comparator.comparing(Country::getPopulation));
            Optional<Country> menosP = WORLD_COUNTRIES.stream()
                    .filter(country -> country.getContinent().equals(c))
                    .min(Comparator.comparing(Country::getPopulation));
            System.out.println("    Pais mas poblado: " + masP
                              + "\n    Menos poblado: " + menosP);
        }
        /* 15. La población mundial como suma de la población de todos los países. */
        System.out.println("---- Poblacion mundial ----");
        AtomicLong poblacionMundial = new AtomicLong();
        WORLD_COUNTRIES.stream()
                .forEach(country -> poblacionMundial.addAndGet(country.getPopulation()));
        System.out.println(poblacionMundial + " habitantes");
        /* 16. La población total de Europa. */
        System.out.println("---- Poblacion Europa ----");
        AtomicLong poblacionEuropa = new AtomicLong();
        WORLD_COUNTRIES.stream()
                .filter(country -> country.getContinent().equals(Continent.EUROPE))
                .forEach(country -> poblacionEuropa.addAndGet(country.getPopulation()));
        System.out.println(poblacionEuropa + " habitantes");
        /* 17. La población de cada continente. */
        System.out.println("---- Poblacion cada continente -----");

        for (Continent c: Continent.values()) {
            System.out.print(c + ": ");
            AtomicLong poblacionContinente = new AtomicLong();
            WORLD_COUNTRIES.stream()
                    .filter(country -> country.getContinent().equals(c))
                    .forEach(country -> poblacionContinente.addAndGet(country.getPopulation()));
            System.out.println(poblacionContinente);
        }
        /* 18. La población de cada continente ordenada de mayor a menor. */

        System.out.println("---- Poblacion cada continente ordenada -----");
         // Map<Continent, AtomicLong> mapaContinentePoblacion = new Map<Continent, AtomicLong>(); // hacer long
        for (Continent c: Continent.values()) {
            System.out.print(c + ": ");
            AtomicLong poblacionContinente = new AtomicLong();
            WORLD_COUNTRIES.stream()
                    .filter(country -> country.getContinent().equals(c))
                    .forEach(country -> poblacionContinente.addAndGet(country.getPopulation()));
            System.out.println(poblacionContinente);
        }
        /* 19. El porcentaje de población que vive en cada continente ordenado de mayor a menor. */
        /* 20. Los cinco países con mayor población. */
        /* 21. La suma de la población de los tres países más poblados del mundo. */
        /* 22. El porcentaje de población que suponen los tres países mas poblados del mundo respecto del total de la población mundial. */
        /* 23. El porcentaje de la población del país más poblado de cada continente respecto de la población total de cada continente. */
        /* 24. El porcentaje de la población que suponen los dos países más poblados de cada continente respecto de la población total de cada continente. */
        /* 25. El porcentaje que supone el total de la población europea respecto del total mundial. */
        /* 26. Lista de todos los países con mayor población que España. */
        /* 27. Lista de los cinco países más grandes del mundo (por superficie). */
        /* 28. Los cinco países con mayor densidad de población. */
        /* 29. Nombres de los países de Asia. */
        /* 30. Ciudades capitales de los países de África. */
        /* 31. Nombres de las capitales de los países de Europa. */
        /* 32. Lista de todos los continentes. */
        /* 33. Continentes cuyo nombre empieza por la letra A. */
        /* 34. Lista de las regiones de Europa. */
        /* 35. Regiones clasificadas por continente. */
        /* 36. Un mapa de los países de Europa usando como clave la ISO3. */
        /* 37. Mapa de los países de Europa usando la clave ISO3 y ordenado por habitantes de su capital de manera descendente. */
        /* 38. Capitales europeas clasificadas por región. */
        /* 39. País más grande de cada continente. */
        /* 40. País más poblado de cada continente. */
        /* 41. País más poblado de cada región ordenado por continente. */
        /* 42. Los tres países más grandes de cada continente. */
        /* 43. Los tres países más grandes de cada región. */
        /* 44. Las cinco capitales con mayor población del mundo. */
        /* 45. Cuantos países hay en cada continente ordenados por cantidad. */

    }
}
