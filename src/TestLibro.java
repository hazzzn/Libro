public class TestLibro {
    public static void main(String[] args) {
        // 1. Crear dos objetos Libro distintos con exactamente los mismos datos
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 1605);
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes", 1605);

        System.out.println("Libro 1: " + libro1);
        System.out.println("Libro 2: " + libro2);

        // 2. Comparar ambos objetos con == y con equals()
        System.out.println("libro1 == libro2: " + (libro1 == libro2));           // false
        System.out.println("libro1.equals(libro2): " + libro1.equals(libro2));   // true

        // 3. Comprobar equals(null)
        System.out.println("libro1.equals(null): " + libro1.equals(null));       // false

        // 4. Comprobar equals() con un objeto de otra clase (String)
        System.out.println("libro1.equals(\"El Quijote\"): " + libro1.equals("El Quijote")); // false

        // 5. Comprobar reflexividad: libro1.equals(libro1)
        System.out.println("libro1.equals(libro1): " + libro1.equals(libro1));   // true

        // Comprobación extra de hashCode()
        System.out.println("hashCode libro1: " + libro1.hashCode());
        System.out.println("hashCode libro2: " + libro2.hashCode());


    }
}
