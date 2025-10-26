/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktik;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author zettopiaa
 */
public class LatihanB {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Masukkan kalimat: ");
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                System.out.println("Tidak ada teks yang dimasukkan.");
                return;
            }

            // Pisah berdasarkan spasi (regex: satu atau lebih spasi)
            String[] words = line.trim().split("\\s+");
            System.out.println("Jumlah kata: " + words.length);

        } catch (IOException e) {
            System.err.println("Terjadi kesalahan input: " + e.getMessage());
        }
    }
}
