package com.andikaaa;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;

    public static class NimTidakValidException extends Exception {
        public NimTidakValidException(String pesan) {
            super(pesan);
        }
    }

    public Mahasiswa(String nim, String nama, double ipk)
            throws NimTidakValidException {

        if (nim == null || !nim.matches("\\d{7}")) {
            throw new NimTidakValidException(
                "NIM harus terdiri dari 7 angka!"
            );
        }

        this.nim = nim;
        this.nama = nama.trim();
        this.ipk = ipk;
    }

    public int getAngkatan() {
        return Integer.parseInt(nim.substring(0, 2)) + 2000;
    }

    public int getLamaStudi() {
        return LocalDate.now().getYear() - getAngkatan();
    }

    public String getInisial() {
        String[] kata = nama.trim().split("\\s+");
        StringBuilder inisial = new StringBuilder();

        for (String k : kata) {
            if (!k.isEmpty()) {
                inisial.append(k.charAt(0));
            }
        }

        return inisial.toString().toUpperCase(Locale.ROOT);
    }

    public void tampil() {
        Locale indonesia = Locale.forLanguageTag("id-ID");

        System.out.println("\n===== DATA MAHASISWA =====");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama.toUpperCase(Locale.ROOT));
        System.out.println("Inisial      : " + getInisial());
        System.out.println("Angkatan     : " + getAngkatan());
        System.out.println("Lama Studi   : " + getLamaStudi() + " tahun");
        System.out.printf(indonesia, "IPK          : %.2f%n", ipk);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("===== INPUT MAHASISWA =====");
            System.out.print("Masukkan NIM  : ");
            String nim = input.nextLine();

            System.out.print("Masukkan Nama : ");
            String nama = input.nextLine();

            System.out.print("Masukkan IPK  : ");
            double ipk = Double.parseDouble(input.nextLine());

            if (ipk < 0 || ipk > 4) {
                throw new IllegalArgumentException(
                    "IPK harus berada antara 0 sampai 4!"
                );
            }

            Mahasiswa mhs = new Mahasiswa(nim, nama, ipk);
            mhs.tampil();

        } catch (NimTidakValidException e) {
            System.out.println("Error NIM: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("IPK harus berupa angka.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
