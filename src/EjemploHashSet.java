import java.util.HashSet;
import java.util.Set;

public class EjemploHashSet {
    public static void main(String[] args) {
        Set<String> tecnologias = new HashSet<>();

        tecnologias.add("Java");
        tecnologias.add("Python");
        tecnologias.add("JavaScript");
        tecnologias.add("Java");
        tecnologias.add("SQL");
        tecnologias.add("Python");
        tecnologias.add("Git");
        tecnologias.add("Docker");

        System.out.println("Elementos en HashSet: " + tecnologias);
        System.out.println("Tamaño: " + tecnologias.size());

        boolean agregado = tecnologias.add("Java");
        System.out.println("¿Se agregó Java? " + agregado);

        boolean agregado2 = tecnologias.add("Kotlin");
        System.out.println("¿Se agregó Kotlin? " + agregado2);

        System.out.println("\n--- Operaciones fundamentales ---");
        System.out.println("¿Contiene Java? " + tecnologias.contains("Java"));
        System.out.println("¿Contiene C++? " + tecnologias.contains("C++"));

        boolean eliminado = tecnologias.remove("Git");
        System.out.println("¿Se eliminó Git? " + eliminado);

        boolean eliminadoInexistente = tecnologias.remove("Git");
        System.out.println("¿Se eliminó Git otra vez? " + eliminadoInexistente);

        System.out.println("Tamaño actual: " + tecnologias.size());
        System.out.println("¿Está vacío? " + tecnologias.isEmpty());

        System.out.println("\nRecorrido con for-each:");
        for (String tecnologia : tecnologias) {
            System.out.println("- " + tecnologia);
        }

        tecnologias.clear();
        System.out.println("\nDespués de clear():");
        System.out.println("Elementos: " + tecnologias);
        System.out.println("Tamaño: " + tecnologias.size());
        System.out.println("¿Está vacío? " + tecnologias.isEmpty());
    }
}