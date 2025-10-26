/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktik;

import java.nio.file.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 *
 * @author zettopiaa
 */
public class LatihanC {
     public static void main(String[] args) {
        Path input = Paths.get("input.txt");
        Path output = Paths.get("count.txt");

        Map<String, Integer> freq = new HashMap<>();

        // Baca file baris demi baris
        try (BufferedReader br = Files.newBufferedReader(input, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                // Hapus tanda baca sederhana dan ubah ke huruf kecil
                line = line.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();
                String[] words = line.trim().split("\\s+");
                for (String w : words) {
                    if (!w.isEmpty()) {
                        freq.put(w, freq.getOrDefault(w, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
            return;
        }

        // Tulis hasil ke count.txt
        try (BufferedWriter bw = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Integer> entry : freq.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }
            System.out.println("Hasil disimpan di count.txt");
        } catch (IOException e) {
            System.err.println("Gagal menulis file: " + e.getMessage());
        }
    }
}
