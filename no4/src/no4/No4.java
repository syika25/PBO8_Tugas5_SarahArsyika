/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package no4;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class No4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan banyak angka : ");
        int a = sc.nextInt();
        
        int total = 0, angka = 1;
        for(int i = 1; i <= a; i++){
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }
        
        System.out.println("\nTotal penjumlahan : " + total);
    }
    
}
