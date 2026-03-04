/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Programas;

import java.util.Scanner;

/**
 *
 * @author Maro
 */
public class calculo {
    public static void main(String args[]){
        
        String empleado;
        double htrabajadas, tarifahora, sbruto, descuento, sneto;
        
        Scanner lectura = new Scanner(System.in);
        
        System.out.print("Nombre del Empleado: ");
        empleado =  lectura.next();
        
        System.out.print("Horas trabajadas: ");
        htrabajadas =  lectura.nextDouble();
        
        System.out.print("Tarifa por hora: ");
        tarifahora =  lectura.nextDouble();
        
        System.out.println("");
        
        sbruto = htrabajadas * tarifahora;
        descuento = sbruto * 0.13;
        sneto = sbruto - descuento;
        
        //Cambios para visualizarlo en GITHUB
        System.out.println("");
        System.out.println("RESULTADOS");
        System.out.println("==================");
        System.out.println("");
        System.out.println("");
        
        System.out.println("Nombre del Empleado: " + empleado);
        System.out.println("");
        
        System.out.println("Sueldo Bruto: " + sbruto);
        System.out.println("Descuento: " + descuento);
        System.out.println("Sueldo Neto: " + sneto);
        
        
    }
}
