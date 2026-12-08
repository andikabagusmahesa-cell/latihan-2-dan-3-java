package com.andikaaa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Produk {
    private String kodeProduk;
    private String nama;
    private int harga;
    private int stok;
    private LocalDate tanggalMasuk;

    public Produk(String nama, int harga, int stok) {
        Random random = new Random();
        this.kodeProduk = "P" + (random.nextInt(9000) + 1000);
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
        this.tanggalMasuk = LocalDate.now();
    }

    public int hargaSetelahDiskon(double persen) {
        if (persen < 0 || persen > 100) {
            throw new IllegalArgumentException(
                "Diskon harus antara 0 sampai 100 persen!"
            );
        }

        double hargaDiskon = harga - (harga * persen / 100);
        return (int) Math.round(hargaDiskon);
    }

    public void lihatData() {
        Locale indonesia = Locale.forLanguageTag("id-ID");
        DateTimeFormatter formatTanggal =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("\n===== DATA PRODUK =====");
        System.out.println("Kode Produk   : " + kodeProduk);
        System.out.println("Nama Produk   : " + nama);
        System.out.printf(indonesia, "Harga         : Rp%,d%n", harga);
        System.out.printf(indonesia, "Stok          : %,d%n", stok);
        System.out.println("Tanggal Masuk : "
            + tanggalMasuk.format(formatTanggal));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("===== INPUT PRODUK =====");
            System.out.print("Nama Produk  : ");
            String nama = input.nextLine();

            System.out.print("Harga Produk : ");
            int harga = Integer.parseInt(input.nextLine());

            System.out.print("Stok Produk  : ");
            int stok = Integer.parseInt(input.nextLine());

            if (harga < 0 || stok < 0) {
                throw new IllegalArgumentException(
                    "Harga dan stok tidak boleh negatif!"
                );
            }

            Produk produk = new Produk(nama, harga, stok);
            int pilihan;

            do {
                System.out.println("\n===== MENU PRODUK =====");
                System.out.println("1. Lihat Data Produk");
                System.out.println("2. Hitung Diskon");
                System.out.println("3. Keluar");
                System.out.print("Pilih menu: ");

                pilihan = Integer.parseInt(input.nextLine());

                switch (pilihan) {
                    case 1:
                        produk.lihatData();
                        break;
                    case 2:
                        System.out.print("Masukkan diskon (%): ");
                        double persen = Double.parseDouble(input.nextLine());

                        try {
                            int hasil = produk.hargaSetelahDiskon(persen);
                            System.out.printf(
                                Locale.forLanguageTag("id-ID"),
                                "Harga setelah diskon: Rp%,d%n", hasil
                            );
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.println("Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak tersedia.");
                }
            } while (pilihan != 3);

        } catch (NumberFormatException e) {
            System.out.println("Input angka tidak valid.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
