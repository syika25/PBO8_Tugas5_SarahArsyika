/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package no5;

/**
 *
 * @author SARAH ARSYIKA
 */
public class No5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        System.out.println("Half Triangle");
        int n = 5;
        for(int i = 1; i <= n; i++){
            for(int j = n; j > i; j--){
                System.out.print(" ");
            }
            for(int k = 1; k < i*2; k++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\nFull Triangle");
        int s = 3;
        for(int i = 1; i <= s; i++){
            for(int j = i; j < s; j++){
                System.out.print(" ");
            }
            for(int k = 1; k <= (2 * i - 1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        for(int i = s - 1; i >= 1; i--){
            for(int j = s; j > i; j--){
                System.out.print(" ");
            }
            for(int k = 1; k <= (2 * i - 1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
