/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package no3;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class No3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan banyak baris : ");
        int b = sc.nextInt();
        
        int angka = 1;
        for(int i = 1; i <= b; i++){
            for(int s = 1; s <= i; s++){
                System.out.print(angka + " ");
                angka++;
            }
            System.out.println();
        }
    }
    
}
