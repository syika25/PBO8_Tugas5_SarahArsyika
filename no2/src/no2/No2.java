/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package no2;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class No2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah bilangan : ");
        int jb = sc.nextInt();
        
        int total = 0;
        for(int i = 1; i <= jb; i++){
            System.out.print("Masukkan bilangan ke-" + i + " : ");
            int b = sc.nextInt();
            total += b;
        }
        
        double rata = (double) total / jb;
        
        System.out.println("\nTotal jumlah bilangan = " + jb);
        System.out.println("Rata-rata = " + rata);
    }
    
}
