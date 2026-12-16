/**
 * Main
 */
public class Main {
public static void main(String[] args) {
    
    Datospersonales persona = new Datospersonales("Juan", 25, "Hombre");

    System.out.println("Nombre: " + persona.getNombre());
    System.out.println("Edad: " + persona.getEdad());
    System.out.println("Sexo: " + persona.getSexo());
}
}