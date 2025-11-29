import java.util.*;

class Kontak { // Class untuk menyimpan data kontak
    String nama;
    String nomor;

    Kontak(String n, String h) {
        nama = n;
        nomor = h;
    }
}

public class PhonebookApp {

    static Scanner in = new Scanner(System.in);
    static ArrayList<Kontak> daftar = new ArrayList<>();

    // ============ 1. Tambah Kontak ============
    static void tambah() {
        System.out.print("Nama: ");
        String nama = in.nextLine();

        System.out.print("Nomor HP: ");
        String nomor = in.nextLine();

        daftar.add(new Kontak(nama, nomor));
        System.out.println("Kontak ditambahkan.\n");
    }

    // ============ 2. Tampil Kontak ============
    static void tampil() {
        if (daftar.isEmpty()) {
            System.out.println("Daftar kontak kosong.\n");
            return;
        }

        System.out.println("=== DAFTAR KONTAK ===");
        for (var k : daftar) {
            System.out.println(k.nama + " - " + k.nomor);
        }
        System.out.println();
    }

    // ============ 3. Sorting Nama (Selection Sort) ============
    // Kompleksitas: Best O(n^2), Worst O(n^2)
    static void sortNama() {

        for (int i = 0; i < daftar.size() - 1; i++) {
            int min = i;

            for (int j = i + 1; j < daftar.size(); j++) {
                if (daftar.get(j).nama.compareToIgnoreCase(daftar.get(min).nama) < 0) {
                    min = j;
                }
            }

            Collections.swap(daftar, i, min);
        }

        System.out.println("Sorting nama selesai (Selection Sort). Kompleksitas O(n^2)\n");
        tampil(); // otomatis tampil hasil sorting
    }

    // ============ 4. Searching Nama (Linear Search) ============
    // Kompleksitas: Best O(1), Worst O(n)
    static void search() {
        System.out.print("Cari nama: ");
        String key = in.nextLine();

        for (var k : daftar) {
            if (k.nama.equalsIgnoreCase(key)) {
                System.out.println("Ditemukan: " + k.nama + " - " + k.nomor);
                System.out.println("Kompleksitas Searching: O(n)\n");
                return;
            }
        }

        System.out.println("Kontak tidak ditemukan.\n");
    }

    // ============ 5. Rekursif: Hitung Total Kontak ============
    // Kompleksitas: O(n)
    static int total(int index) {
        if (index == daftar.size()) return 0;
        return 1 + total(index + 1);
    }

    // ============ MAIN PROGRAM ============
    public static void main(String[] args) {

        int pilih = -1;

        do {
            System.out.println("=== PHONEBOOK APP ===");
            System.out.println("1. Tambah Kontak");
            System.out.println("2. Tampil Kontak");
            System.out.println("3. Sorting Nama");
            System.out.println("4. Searching Kontak");
            System.out.println("5. Total Kontak (Rekursif)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            // Input aman (tidak menyebabkan error VS Code)
            String input = in.nextLine().trim();

            // Validasi input angka
            if (!input.matches("\\d+")) {
                System.out.println("Input harus berupa angka!\n");
                continue;
            }

            pilih = Integer.parseInt(input);

            if (pilih == 1) tambah();
            else if (pilih == 2) tampil();
            else if (pilih == 3) sortNama();
            else if (pilih == 4) search();
            else if (pilih == 5) {
                System.out.println("Total Kontak: " + total(0));
                System.out.println("Kompleksitas Rekursif: O(n)\n");
            }
            else if (pilih == 0) System.out.println("Keluar...\n");
            else System.out.println("Pilihan tidak valid!\n");

        } while (pilih != 0);
    }
}