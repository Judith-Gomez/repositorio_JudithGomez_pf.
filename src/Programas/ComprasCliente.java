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
    public static void main(String[] args){
        // Declaración de variables
        String nombre;
        double compra1, compra2, compra3, total, promedio;

        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el nombre del cliente: ");
        nombre = lectura.nextLine();

        System.out.print("Ingrese compra 1: ");
        compra1 = lectura.nextDouble();

        System.out.print("Ingrese compra 2: ");
        compra2 = lectura.nextDouble();

        System.out.print("Ingrese compra 3: ");
        compra3 = lectura.nextDouble();

        // Proceso de datos
        total = compra1 + compra2 + compra3;
        promedio = total / 3;

        // Salida de datos
        System.out.println("Cliente: " + nombre);
        System.out.println("Total compras: " + total);
        System.out.println("Promedio compras: " + promedio);
    }
}