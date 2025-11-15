
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Clase que representa un registro del restaurante
class Restaurante {
    private String codigo;
    private String alimento;
    private int cantidad;
    private double precioTotal;

    public Restaurante(String codigo, String alimento, int cantidad, double precioTotal) {
        this.codigo = codigo;
        this.alimento = alimento;
        this.cantidad = cantidad;
        this.precioTotal = precioTotal;
    }

    public void mostrarDatos() {
        System.out.println("--------------------------------");
        System.out.println("Código: " + codigo);
        System.out.println("Alimento: " + alimento);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio Total: Q" + precioTotal);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Restaurante> lista = new ArrayList<>();
        String opcion = "s";

        while (opcion.equalsIgnoreCase("s")) {
            System.out.print("Ingrese el código: ");
            String codigo = sc.nextLine();

            System.out.print("Ingrese el nombre del alimento: ");
            String alimento = sc.nextLine();

            System.out.print("Ingrese la cantidad: ");
            int cantidad = sc.nextInt();

            System.out.print("Ingrese el precio total: ");
            double precioTotal = sc.nextDouble();
            sc.nextLine(); 
            Restaurante r = new Restaurante(codigo, alimento, cantidad, precioTotal);
            lista.add(r);
            System.out.print("¿Desea ingresar otro registro? (si,no): ");
            opcion = sc.nextLine();
        }
        System.out.println("\n====== LISTA DE PEDIDOS INGRESADOS ======");
        for (Restaurante r : lista) {
            r.mostrarDatos();
        }
    }
}
