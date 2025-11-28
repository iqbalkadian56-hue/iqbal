/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uts.pbo;

/**
 *
 * @author Hype AMD
 */
public class Main {
    public static void main(String[] args) {

        // === TEST KELAS USER ===
        System.out.println("=== DATA USER ===");
        User u1 = new User(
            "Rudi Hartono",
            "rudi@gmail.com",
            "Bandung",
            "08123456789"
        );
        u1.tampilkanInfo();

        System.out.println("\n===============================\n");

        // === TEST KELAS MAHASISWA ===
        System.out.println("=== DATA MAHASISWA ===");
        Mahasiswa m1 = new Mahasiswa(
            "Iqbal Kadiansyah",
            "iqbalkadiansyah@gmail.com",
            "bandung",
            "082258679330",
            "M15121404112",
            "Informatika",
            3.85
        );
        m1.tampilkanInfo();

        System.out.println("\n===============================\n");

        // === TEST KELAS DOSEN ===
        System.out.println("=== DATA DOSEN ===");
        Dosen d1 = new Dosen(
            "siti mariyam",
            "siti@univ.ac.id",
            "bandung",
            "081211223344",
            "D98765",
            "Pemrograman Berorientasi Objek"
        );
        d1.tampilkanInfo();
        d1.mengajar();

        System.out.println("\n===============================\n");

        // === TEST KELAS MATA KULIAH ===
        System.out.println("=== DATA MATA KULIAH ===");
        MataKuliah mk1 = new MataKuliah(
            "MK001",
            "pemograman beorientasi objek",
            3
        );
        mk1.tampilkanInfo();

        System.out.println("\n===============================\n");

        System.out.println("=== PROGRAM SELESAI ===");
    }
}
