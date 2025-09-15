package t1;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);
        System.out.println("--- Proyecto Integrador ---");

        // Sección para crear un objeto Libro
        System.out.println("\n*** Creación de Libro ***");
        System.out.print("Ingrese el título del libro: ");
        String titulo = scanner.nextLine();
        System.out.print("Ingrese el autor del libro: ");
        String autor = scanner.nextLine();
        System.out.print("Ingrese el número de páginas: ");
        int paginas = scanner.nextInt();
        scanner.nextLine(); 
        // creamos el objeto libro 
        Libro libroUsuario = new Libro(titulo, autor, paginas);
        System.out.println("\nSe creó el libro:");
        System.out.println(libroUsuario.toString());

        // Creamos el objeto CuentaBancaria
        System.out.println("\n*** Creación de Cuenta Bancaria ***");
        System.out.print("Ingrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();
        System.out.print("Ingrese el saldo inicial: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine(); 
        System.out.print("Ingrese el tipo de cuenta (Ahorros/Corriente): ");
        String tipoCuenta = scanner.nextLine();

        //creamos el objeto CuentaBancaria
        Cuenta_bancaria cuentaUsuario = new Cuenta_bancaria(numeroCuenta, saldo, tipoCuenta);
        System.out.println("\nCuenta Bancaria creada:");
        System.out.println(cuentaUsuario.toString());

        // Sección para crear un objeto Estudiante
        System.out.println("\n*** Creación de Estudiante ***");
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese la edad del estudiante: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer
        System.out.print("Ingrese el curso del estudiante: ");
        String curso = scanner.nextLine();

        Estudiante estudianteUsuario = new Estudiante(nombre, edad, curso);
        System.out.println("\nEstudiante creado:");
        System.out.println(estudianteUsuario.toString());

        scanner.close();
    }
}    
