/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Tugas1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double nilaiAkhir;
        String grade = "", predikat = "";
        
        System.out.println("==========================");
        System.out.println(" SISTEM PENILAIAN MAHASISWA ");
        System.out.println("==========================");
        
        System.out.print("Masukkan Nilai Kehadiran (%)");
        double kehadiran = input.nextDouble();
        System.out.print("Masukkan Nilai Tugas (%)");
        double tugas = input.nextDouble();
        System.out.print("Masukkan Nilai Uts (%)");
        double Uts = input.nextDouble();
        System.out.print("Masukkan Nilai Uas (%)");
        double Uas = input.nextDouble();
        
     
  
        nilaiAkhir = (10 * kehadiran)+ 
                (20 * tugas) +
                (30 * Uts) +
                (40 * Uas);
    
    if (nilaiAkhir >= 80){
        grade = "A";
        predikat = "Sangat Baik";
       }else if (nilaiAkhir >= 70){
        grade = "B";
        predikat = "Baik";
       }else if (nilaiAkhir >= 60){
        grade = "C";
        predikat = "Cukup";
       }else if (nilaiAkhir >= 55){
        grade = "D";
        predikat = "Kurang";
       } else {
        grade = "E";
        predikat = "Sangat Kurang";
       }
    
       if (kehadiran < 75){
            String status = "Tidak Lulus (Kehadiran Kurang)";
       }else if (nilaiAkhir >= 60) {
            String status = "Lulus";
       }else {
            String status = "Tidak Lulus";
       }
       
    System.out.println("\n========= HASIL PENILAIAN ==========");
    System.out.println("Nilai Akhir : %.2f%, nilaiAkhir");
    System.out.println("Grade     :" + grade );
    System.out.println("Predikat  :" + predikat);
        String status = null;
    System.out.println("Status    :" + status);
    System.out.println("====================");
  
    }
}