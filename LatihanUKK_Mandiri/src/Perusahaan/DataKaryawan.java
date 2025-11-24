/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Perusahaan;

/**
 *
 * @author Lab Studio
 */
public class DataKaryawan {
      public static void main(String[] args) {
        Karyawan karyawan = new Karyawan();

        karyawan.setNIP("20212213092009");
        karyawan.setNama("Nasyai");
        karyawan.setDivisi("Marketing");

        System.out.println("====== DATA KARYAWAN ======");
        System.out.println("NIP    : " + karyawan.getNIP());
        System.out.println("Nama   : " + karyawan.getNama());
        System.out.println("Divisi : " + karyawan.getDivisi());
    
}
}