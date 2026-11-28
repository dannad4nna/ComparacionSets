import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class OperacionesSets {
    public static void main(String[] args) {
        operacionesMatematicas();
        operacionesTreeSet();
        ordenPersonalizado();
    }

    private static void operacionesMatematicas() {
        System.out.println("===== OPERACIONES MATEMÁTICAS DE CONJUNTOS =====");

        Set<String> grupoA = new HashSet<>();
        grupoA.add("Java");
        grupoA.add("Python");
        grupoA.add("SQL");
        grupoA.add("Git");

        Set<String> grupoB = new HashSet<>();
        grupoB.add("Python");
        grupoB.add("Docker");
        grupoB.add("Git");
        grupoB.add("JavaScript");

        System.out.println("Grupo A: " + new TreeSet<>(grupoA));
        System.out.println("Grupo B: " + new TreeSet<>(grupoB));

        Set<String> union = new HashSet<>(grupoA);
        union.addAll(grupoB);


        Set<String> interseccion = new HashSet<>(grupoA);
        interseccion.retainAll(grupoB);

        Set<String> diferencia = new HashSet<>(grupoA);
        diferencia.removeAll(grupoB);

        Set<String> diferenciaInversa = new HashSet<>(grupoB);
        diferenciaInversa.removeAll(grupoA);

        // Se imprimen dentro de un TreeSet para mostrar un orden estable
        System.out.println("Unión (A ∪ B): " + new TreeSet<>(union));
        System.out.println("Intersección (A ∩ B): " + new TreeSet<>(interseccion));
        System.out.println("Diferencia (A - B): " + new TreeSet<>(diferencia));
        System.out.println("Diferencia (B - A): " + new TreeSet<>(diferenciaInversa));

        System.out.println("A después de las operaciones: " + new TreeSet<>(grupoA));
        System.out.println();
    }

    private static void operacionesTreeSet() {
        System.out.println("===== OPERACIONES ADICIONALES DE TreeSet =====");

        TreeSet<Integer> calificaciones = new TreeSet<>();
        calificaciones.add(65);
        calificaciones.add(70);
        calificaciones.add(75);
        calificaciones.add(80);
        calificaciones.add(85);
        calificaciones.add(90);
        calificaciones.add(95);

        System.out.println("Calificaciones: " + calificaciones);
        System.out.println("Mínimo: " + calificaciones.first());
        System.out.println("Máximo: " + calificaciones.last());


        System.out.println("lower(80): " + calificaciones.lower(80));       // mayor elemento < 80
        System.out.println("higher(80): " + calificaciones.higher(80));     // menor elemento > 80
        System.out.println("floor(82): " + calificaciones.floor(82));       // mayor elemento <= 82
        System.out.println("ceiling(82): " + calificaciones.ceiling(82));   // menor elemento >= 82


        System.out.println("floor(80): " + calificaciones.floor(80));       // incluye el 80
        System.out.println("ceiling(80): " + calificaciones.ceiling(80));   // incluye el 80


        System.out.println("lower(65): " + calificaciones.lower(65));
        System.out.println("higher(95): " + calificaciones.higher(95));


        System.out.println("subSet(70, true, 90, true): "
                + calificaciones.subSet(70, true, 90, true));
        System.out.println("subSet(70, false, 90, false): "
                + calificaciones.subSet(70, false, 90, false));
        System.out.println("headSet(80): " + calificaciones.headSet(80));             // < 80
        System.out.println("headSet(80, true): " + calificaciones.headSet(80, true)); // <= 80
        System.out.println("tailSet(80): " + calificaciones.tailSet(80));             // >= 80
        System.out.println("tailSet(80, false): " + calificaciones.tailSet(80, false)); // > 80
        System.out.println();
    }

    private static void ordenPersonalizado() {
        System.out.println("===== ORDEN PERSONALIZADO =====");

        String[] datos = {"java", "Python", "SQL", "git", "Docker", "JAVA", "Sql"};

        // Orden natural
        TreeSet<String> natural = new TreeSet<>();
        for (String dato : datos) {
            natural.add(dato);
        }
        System.out.println("Orden natural: " + natural);

        // Sin distinguir mayúsculas y minúsculas
        TreeSet<String> sinMayusculas = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (String dato : datos) {
            sinMayusculas.add(dato);
        }
        System.out.println("CASE_INSENSITIVE_ORDER: " + sinMayusculas);

        // Orden inverso
        TreeSet<String> inverso = new TreeSet<>(Comparator.reverseOrder());
        for (String dato : datos) {
            inverso.add(dato);
        }
        System.out.println("reverseOrder: " + inverso);

        // Por longitud y luego alfabético
        TreeSet<String> porLongitud = new TreeSet<>(
                Comparator.comparingInt(String::length)
                        .thenComparing(String.CASE_INSENSITIVE_ORDER));
        for (String dato : datos) {
            porLongitud.add(dato);
        }
        System.out.println("Por longitud y luego alfabético: " + porLongitud);
    }
}
