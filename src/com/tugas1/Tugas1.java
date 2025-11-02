package com.tugas1;

import java.util.Scanner;

public class Tugas1 {
    
    String[] namaMenu = {"Nasi Padang", "Ayam Goreng", "Teh Manis", "Kopi"};
    double[] hargaMenu = {25000, 20000, 5000, 8000};
    String[] kategoriMenu = {"Makanan", "Makanan", "Minuman", "Minuman"};

    String[] pesanan = new String[4];
    int[] jumlahPesanan = new int[4];
    int jumlahItemDipesan = 0;

    public void tampilkanMenuRestoran() {
        System.out.println("=== MENU RESTORAN ===");
        for (int i = 0; i < namaMenu.length; i++) {
            System.out.println((i + 1) + ". " + namaMenu[i] + " (" + kategoriMenu[i] + ") - Rp " + hargaMenu[i]);
        }
    }

    public void inputPemesanan() {
        Scanner input = new Scanner(System.in);
        System.out.println("\n=== INPUT PEMESANAN ===");
        for (int i = 0; i < 4; i++) {
            System.out.print("Masukkan nama menu (atau ketik 'selesai' untuk berhenti): ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai")) {
                break;
            }

            boolean ditemukan = false;
            for (int j = 0; j < namaMenu.length; j++) {
                if (nama.equalsIgnoreCase(namaMenu[j])) {
                    System.out.print("Masukkan jumlah: ");
                    int jumlah = input.nextInt();
                    input.nextLine(); // bersihkan buffer

                    pesanan[jumlahItemDipesan] = namaMenu[j];
                    jumlahPesanan[jumlahItemDipesan] = jumlah;
                    jumlahItemDipesan++;
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan) {
                System.out.println("Menu tidak ditemukan!");
            }

            if (jumlahItemDipesan >= 4) {
                System.out.println("Maksimal 4 menu yang dapat dipesan!");
                break;
            }
        }
    }

    public double hitungTotalBiaya() {
        double total = 0;
        for (int i = 0; i < jumlahItemDipesan; i++) {
            for (int j = 0; j < namaMenu.length; j++) {
                if (pesanan[i].equalsIgnoreCase(namaMenu[j])) {
                    total += hargaMenu[j] * jumlahPesanan[i];
                }
            }
        }
        return total;
    }

    public double hitungDiskon(double total) {
        double diskon = 0;

        if (total > 100000) {
            diskon = total * 0.10;
        }
        return diskon;
    }

    public boolean dapatGratisMinuman(double total) {
        return total > 50000;
    }

    public void cetakStruk() {
        double total = hitungTotalBiaya();
        double pajak = total * 0.10;
        double biayaPelayanan = 20000;
        double diskon = hitungDiskon(total);
        double totalSetelahDiskon = total - diskon + pajak + biayaPelayanan;

        System.out.println("\n=== STRUK PEMESANAN ===");
        for (int i = 0; i < jumlahItemDipesan; i++) {
            double hargaItem = 0;
            for (int j = 0; j < namaMenu.length; j++) {
                if (pesanan[i].equalsIgnoreCase(namaMenu[j])) {
                    hargaItem = hargaMenu[j];
                }
            }
            System.out.println(pesanan[i] + " x " + jumlahPesanan[i] + " = Rp " + (hargaItem * jumlahPesanan[i]));
        }

        System.out.println("---------------------------");
        System.out.println("Total Pesanan       : Rp " + total);
        System.out.println("Pajak (10%)         : Rp " + pajak);
        System.out.println("Biaya Pelayanan     : Rp " + biayaPelayanan);
        if (diskon > 0) System.out.println("Diskon (10%)        : -Rp " + diskon);
        if (dapatGratisMinuman(total)) System.out.println("Promo: Gratis 1 minuman!");
        System.out.println("---------------------------");
        System.out.println("Total Bayar         : Rp " + totalSetelahDiskon);
    }

    public void tampilkanMenuUtama() {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tampilkan Menu Restoran");
            System.out.println("2. Input Pemesanan");
            System.out.println("3. Cetak Struk");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // bersihkan buffer

            switch (pilihan) {
                case 1:
                    tampilkanMenuRestoran();
                    break;
                case 2:
                    inputPemesanan();
                    break;
                case 3:
                    cetakStruk();
                    break;
                case 4:
                    System.out.println("Terima kasih telah berkunjung!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 4);
    }

    public static void main(String[] args) {
        Tugas1 program = new Tugas1();
        program.tampilkanMenuUtama();
    }
}