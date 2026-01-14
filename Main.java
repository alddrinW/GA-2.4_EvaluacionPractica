public class Main {

    public static void main(String[] args) {

        System.out.println("  SISTEMA DE GESTIÓN DE ENVÍOS  ");

        // Crear paquetes de ejemplo
        Package<String> p1 = new Package<>("PKG001", "Documentos confidenciales", PackageType.STANDARD, 3);
        Package<String> p2 = new Package<>("PKG002", "Vidrio delicado", PackageType.FRAGILE, 1);
        Package<String> p3 = new Package<>("PKG003", "Medicinas urgentes", PackageType.EXPRESS, 2);

        // Ruta lista doblemente enlazada
        RouteManager<Package<String>> route = new RouteManager<>();

        System.out.println("Agregando paquetes a la ruta...");
        route.add(p1);
        route.add(p2);
        route.add(p3);

        // 2. Navegación
        System.out.println("\nNavegación por la ruta:");
        System.out.println("Inicio en: " + (route.current != null ? route.current.data : "ninguno"));

        route.moveNext();
        System.out.println("Siguiente → " + (route.current != null ? route.current.data : "fin"));

        route.moveNext();
        System.out.println("Siguiente → " + (route.current != null ? route.current.data : "fin"));

        route.movePrev();
        System.out.println("Anterior  → " + (route.current != null ? route.current.data : "inicio"));

        // Búsqueda por ID
        System.out.println("\nBúsqueda por ID:");
        Package<String> encontrado = route.get("PKG002");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado + " | Contenido: " + encontrado.getContent());
        } else {
            System.out.println("Paquete no encontrado");
        }

        // Inventario con HashTable
        System.out.println("\nGestión de inventario (HashTable):");
        HashTable<String, String> inventory = new HashTable<>(10);

        inventory.put(p1.getId(), "En almacén");
        inventory.put(p2.getId(), "En ruta");
        inventory.put(p3.getId(), "Entregado");

        System.out.println("PKG001 → " + inventory.get("PKG001"));
        System.out.println("PKG002 → " + inventory.get("PKG002"));
        System.out.println("PKG003 → " + inventory.get("PKG003"));

        // Ordenamiento por prioridad
        System.out.println("\nOrdenamiento por prioridad (menor número = mayor prioridad):");

        @SuppressWarnings("unchecked")
        Package<String>[] packages = new Package[] { p1, p2, p3 };

        System.out.println("Antes:");
        for (Package<String> p : packages) {
            System.out.printf("%s | Prioridad: %d%n", p, p.getPriority());
        }

        PrioritySorter sorter = new PrioritySorter();
        sorter.insertionSort(packages);

        System.out.println("\nDespués (insertion sort):");
        for (Package<String> p : packages) {
            System.out.printf("%s | Prioridad: %d%n", p, p.getPriority());
        }

        System.out.println("FIN DE PRUEBAS");
    }
}