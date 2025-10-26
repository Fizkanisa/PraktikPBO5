/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktik;

import java.io.*;

/**
 *
 * @author zettopiaa
 */
public class LatihanD {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java LatihanD <fileSumber> <fileTujuan>");
            return;
        }

        String source = args[0];
        String dest = args[1];

        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(dest)) {

            byte[] buffer = new byte[8192]; // buffer 8 KB
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
            System.out.println("Copy selesai dari " + source + " ke " + dest);

        } catch (IOException e) {
            System.err.println("Gagal menyalin file: " + e.getMessage());
        }
    }
}
