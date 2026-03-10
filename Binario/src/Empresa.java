
import java.io.IOException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author janinadiaz
 */
public class Empresa {
    public static void main(String[] args) throws IOException {
        Scanner lea = new Scanner(System.in);
        EmpleadoManager manager = new EmpleadoManager();
        int opcion = 0;

        do {
            System.out.println("\n*******MENU PRINCIPAL*******");
            System.out.println("1- Agregar Empleado.");
            System.out.println("2- Listar Empleados NO despedidos.");
            System.out.println("3- Agregar Venta a Empleado");
            System.out.println("4- Pagar Empleado");
            System.out.println("5- Despedir Empleado");
            System.out.println("6- Imprimir Reporte de Empleado");
            System.out.println("7- Salir");
            System.out.print("Escoja una opcion: ");
            opcion = lea.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    lea.nextLine();
                    String nombre = lea.nextLine();
                    System.out.print("Salario base: ");
                    double salario = lea.nextDouble();
                    manager.addEmployee(nombre, salario);
                    System.out.println("Empleado agregado.");
                    break;

                case 2:
                    System.out.println("--- Empleados activos ---");
                    manager.employeeList();
                    break;

                case 3:
                    System.out.print("Codigo del empleado: ");
                    int codVenta = lea.nextInt();
                    System.out.print("Monto de venta: ");
                    double venta = lea.nextDouble();
                    manager.addSalesTo(codVenta, venta);
                    System.out.println("Venta registrada.");
                    break;

                case 4:
                    System.out.print("Codigo del empleado a pagar: ");
                    int codPago = lea.nextInt();
                    manager.payEmployee(codPago);
                    break;

                case 5:
                    System.out.print("Codigo del empleado a despedir: ");
                    int codDespido = lea.nextInt();
                    boolean result = manager.fireEmployee(codDespido);
                    if (!result) System.out.println("No se encontro el empleado o ya fue despedido.");
                    break;

                case 6:
                    System.out.print("Codigo del empleado: ");
                    int codReporte = lea.nextInt();
                    manager.printEmployee(codReporte);
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 7);

        lea.close();
    }
}