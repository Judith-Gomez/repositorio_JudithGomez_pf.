/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 * @author Judith Gomez
 */
public class ComprasCliente {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = lectura.nextLine();

        System.out.print("Ingrese compra 1: ");
        double compra1 = lectura.nextDouble();

        System.out.print("Ingrese compra 2: ");
        double compra2 = lectura.nextDouble();

        System.out.print("Ingrese compra 3: ");
        double compra3 = lectura.nextDouble();

        // Proceso de datos
        double total = compra1 + compra2 + compra3;
        double promedio = total / 3;
        double igv = total * 0.18;
        double montoAPagar = total + igv;

        // Salida de datos
        System.out.println("Cliente: " + nombre);
        System.out.println("Total sin IGV: " + total);
        System.out.println("Promedio compras: " + promedio);
        System.out.println("IGV (18%): " + igv);
        System.out.println("Monto a pagar: " + montoAPagar);
        System.out.println("Proyecto actualizado en GitHub y Jenkins");
    }
}