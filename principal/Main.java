package principal;

import model.*;
import repositorio.*;
import service.*;


import java.util.List;
import java.util.Scanner;


public class Main{
    public static void main(String[] args) {

        LecturaArchivo leer = new LecturaArchivo();
        List<Venta> listaV = leer.leerArchivo();

        ServiceConsultasBasicas service = new ServiceImp(listaV);

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("--------EMPRESA--------");
            System.out.println("1. mostrar todas las ventas: ");
            System.out.println("2. Mostrar nombres de productos: ");
            System.out.println("3. Ventas que superen 500 mil: ");
            System.out.println("4. ventas que superen ganancias de 200 mil: ");
            System.out.println("5. Productos en mayusculas: ");

            System.out.println("10. salir");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    service.mostrarTodasLasVentas();
                    break;
                case 2:
                    service.mostrarNombresProductos();
                    break;
                case 3:
                    service.ventasSuperenQuinMil();
                    break;
                case 4:
                    service.ventasGananciasSuperenDoscMil();
                    break;
                case 5:
                    service.productosEnMayusculas();
                    break;

                case 10:
                    System.out.println("saliendo....");
                    break;
                default:
                    System.out.println("opcion invalida");
                    break;
            }
        
        } while (opcion != 10);
        scanner.close();

        
    }
}