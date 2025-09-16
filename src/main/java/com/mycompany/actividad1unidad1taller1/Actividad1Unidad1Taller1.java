/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad1taller1;
import java.util.Scanner;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad1Taller1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Crear objetos usando diferentes constructores
        Libro libro1 = new Libro();
        Libro libro2 = new Libro("Don Quijote", "Miguel de Cervantes", 863);
        
        CuentaBancaria cuenta1 = new CuentaBancaria();
        CuentaBancaria cuenta2 = new CuentaBancaria("1234567890", "Corriente");
        CuentaBancaria cuenta3 = new CuentaBancaria("0987654321", 5000.0, "Ahorro");
        
        Estudiante estudiante1 = new Estudiante();
        Estudiante estudiante2 = new Estudiante("Ana", 20);
        Estudiante estudiante3 = new Estudiante("Carlos", 22, "Ingeniería");
        
        // Ingresar datos por consola para crear nuevos objetos
        System.out.println("=== CREAR LIBRO ===");
        System.out.print("Ingrese título: ");
        String titulo = scanner.nextLine();
        System.out.print("Ingrese autor: ");
        String autor = scanner.nextLine();
        System.out.print("Ingrese número de páginas: ");
        int paginas = scanner.nextInt();
        Libro libroPersonalizado = new Libro(titulo, autor, paginas);
        
        System.out.println("\n=== CREAR CUENTA BANCARIA ===");
        System.out.print("Ingrese número de cuenta: ");
        String numCuenta = scanner.nextLine();
        System.out.print("Ingrese saldo inicial: ");
        double saldo = scanner.nextDouble();
        System.out.print("Ingrese tipo de cuenta: ");
        String tipoCuenta = scanner.nextLine();
        CuentaBancaria cuentaPersonalizada = new CuentaBancaria(numCuenta, saldo, tipoCuenta);
        
        System.out.println("\n=== CREAR ESTUDIANTE ===");
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese edad: ");
        int edad = scanner.nextInt();
        System.out.print("Ingrese curso: ");
        String curso = scanner.nextLine();
        Estudiante estudiantePersonalizado = new Estudiante(nombre, edad, curso);
        
        // Mostrar detalles usando toString()
        System.out.println("\n=== DETALLES DE LOS OBJETOS ===");
        System.out.println("Libros:");
        System.out.println(libro1.toString());
        System.out.println(libro2.toString());
        System.out.println(libroPersonalizado.toString());
        
        System.out.println("\nCuentas Bancarias:");
        System.out.println(cuenta1.toString());
        System.out.println(cuenta2.toString());
        System.out.println(cuenta3.toString());
        System.out.println(cuentaPersonalizada.toString());
        
        System.out.println("\nEstudiantes:");
        System.out.println(estudiante1.toString());
        System.out.println(estudiante2.toString());
        System.out.println(estudiante3.toString());
        System.out.println(estudiantePersonalizado.toString());
        
        scanner.close();
    }
}
