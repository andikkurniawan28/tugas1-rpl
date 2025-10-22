/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas1;

import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args) {

        // === 1. Data Menu (Array) ===
        Menu[] makanan = {
            new Menu("Nasi Padang", 25000, "Makanan"),
            new Menu("Ayam Goreng", 20000, "Makanan"),
            new Menu("Sate Ayam", 30000, "Makanan"),
            new Menu("Mie Goreng", 18000, "Makanan")
        };

        Menu[] minuman = {
            new Menu("Teh Manis", 5000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman"),
            new Menu("Kopi Hitam", 10000, "Minuman"),
            new Menu("Es Jeruk", 12000, "Minuman")
        };

        // === 2. Tampilkan Menu ===
        System.out.println("========== DAFTAR MENU RESTORAN ==========");
        System.out.println("\n-- Makanan --");
        for (Menu m : makanan) {
            System.out.println(m.nama + " - Rp" + m.harga);
        }

        System.out.println("\n-- Minuman --");
        for (Menu m : minuman) {
            System.out.println(m.nama + " - Rp" + m.harga);
        }

        System.out.println("==========================================");

        // === 3. Input Pesanan (maksimal 4 menu, tanpa perulangan) ===
        Scanner input = new Scanner(System.in);
        System.out.println("\nMasukkan pesanan Anda (maksimal 4 menu):");

        System.out.print("Menu 1: ");
        String pesanan1 = input.nextLine();
        System.out.print("Jumlah: ");
        int jumlah1 = input.nextInt(); input.nextLine();

        System.out.print("Menu 2: ");
        String pesanan2 = input.nextLine();
        System.out.print("Jumlah: ");
        int jumlah2 = input.nextInt(); input.nextLine();

        System.out.print("Menu 3: ");
        String pesanan3 = input.nextLine();
        System.out.print("Jumlah: ");
        int jumlah3 = input.nextInt(); input.nextLine();

        System.out.print("Menu 4: ");
        String pesanan4 = input.nextLine();
        System.out.print("Jumlah: ");
        int jumlah4 = input.nextInt(); input.nextLine();

        // === 4. Hitung Total Pesanan ===
        double total = 0;
        total += hitungHarga(pesanan1, jumlah1);
        total += hitungHarga(pesanan2, jumlah2);
        total += hitungHarga(pesanan3, jumlah3);
        total += hitungHarga(pesanan4, jumlah4);

        double pajak = total * 0.10;
        double biayaPelayanan = 20000;
        double diskon = 0;
        String promo = "";

        // === 5. Struktur Keputusan (if, if-else, nested if) ===
        if (total > 100000) {
            diskon = total * 0.10;
        } else if (total > 50000) {
            promo = "Beli 1 Gratis 1 untuk kategori Minuman!";
        }

        double totalBayar = total + pajak + biayaPelayanan - diskon;

        // === 6. Cetak Struk Pesanan ===
        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        System.out.println("Total Pesanan: Rp" + total);
        System.out.println("Pajak (10%): Rp" + pajak);
        System.out.println("Biaya Pelayanan: Rp" + biayaPelayanan);
        if (diskon > 0) {
            System.out.println("Diskon 10%: -Rp" + diskon);
        }
        if (!promo.equals("")) {
            System.out.println("Promo: " + promo);
        }
        System.out.println("--------------------------------------");
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);
        System.out.println("======================================");
        System.out.println("Terima kasih telah memesan di Restoran Kami!");
    }

    // === Method bantu untuk menghitung harga berdasarkan menu ===
    public static double hitungHarga(String menu, int jumlah) {
        double harga = 0;

        // Struktur keputusan (nested if)
        if (menu.equalsIgnoreCase("Nasi Padang")) harga = 25000;
        else if (menu.equalsIgnoreCase("Ayam Goreng")) harga = 20000;
        else if (menu.equalsIgnoreCase("Sate Ayam")) harga = 30000;
        else if (menu.equalsIgnoreCase("Mie Goreng")) harga = 18000;
        else if (menu.equalsIgnoreCase("Teh Manis")) harga = 5000;
        else if (menu.equalsIgnoreCase("Jus Alpukat")) harga = 15000;
        else if (menu.equalsIgnoreCase("Kopi Hitam")) harga = 10000;
        else if (menu.equalsIgnoreCase("Es Jeruk")) harga = 12000;
        else System.out.println("Menu " + menu + " tidak ditemukan!");

        return harga * jumlah;
    }
}

