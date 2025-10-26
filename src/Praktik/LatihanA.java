/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktik;

import java.util.Scanner;

/**
 *
 * @author zettopiaa
 */
public class LatihanA {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Masukkan angka kedua: ");
        int b = sc.nextInt();

        System.out.println("Jumlah: " + (a + b));

        sc.close();
    }
}
