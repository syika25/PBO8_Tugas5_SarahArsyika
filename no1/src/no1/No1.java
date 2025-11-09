/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package no1;

import java.util.Scanner;
/**
 *
 * @author SARAH ARSYIKA
 */
public class No1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        int angka, terbesar = 0, terkecil = 0;
        
        for(int i = 1; i <= 10; i++){
            System.out.print("Masukkan angka ke-" + i + " : ");
            angka = sc.nextInt();
                        
            if(i == 1){
                terbesar = angka;
                terkecil = angka;
            }else{
                if(angka > terbesar){
                    terbesar = angka;
                }else if(angka < terkecil){
                    terkecil = angka;
                }
            }
        }
        
        System.out.println("\nBilangan terbesar = " + terbesar);
        System.out.println("Bilangan terkecil = " + terkecil);
    }
    
}
