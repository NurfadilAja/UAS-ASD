import java.util.*;

class Kontak { 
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

    // ============ 1. Tambah Kontak ============ //
    static void tambah() {
        System.out.print("Nama: ");
        String nama = in.nextLine();

        System.out.print("Nomor HP: ");
        String nomor = in.nextLine();

        // Validasi setelah semuanya diinput
        if (!nama.matches("[a-zA-Z ]+")) {
            System.out.println("ERROR: Nama tidak valid.\n");
            return;
        }

        if (!nomor.matches("[0-9]+")) {
            System.out.println("ERROR: Nomor HP tidak valid.\n");
            return;
        }

        daftar.add(new Kontak(nama, nomor));
        System.out.println("Kontak berhasil ditambahkan.\n");
    }

    // ============ 2. Tampil Kontak ============ //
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

    // ============ 3. Sorting Nama (Selection Sort) ============ //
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

        System.out.println("Sorting selesai.\n");
        tampil();
    }

    // ============ 4. Searching Nama (Linear Search) ============ //
    static void search() {
        System.out.print("Cari nama: ");
        String key = in.nextLine();

        for (var k : daftar) {
            if (k.nama.equalsIgnoreCase(key)) {
                System.out.println("Ditemukan: " + k.nama + " - " + k.nomor + "\n");
                return;
            }
        }

        System.out.println("Kontak tidak ditemukan.\n");
    }

    // ============ 5. Rekursif: Hitung Total Kontak ============ //
    static int total(int index) {
        if (index == daftar.size()) return 0;
        return 1 + total(index + 1);
    }

    // ============ MAIN PROGRAM ============ //
    public static void main(String[] args) {

        int pilih = -1;

        do {
            System.out.println("=== PHONEBOOK APP ===");
            System.out.println("1. Tambah Kontak");
            System.out.println("2. Tampil Kontak");
            System.out.println("3. Sorting Nama Kontak");
            System.out.println("4. Searching Kontak");
            System.out.println("5. Total Kontak (Rekursif)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            String input = in.nextLine().trim();

            if (!input.matches("\\d+")) {
                System.out.println("ERROR: Input harus berupa angka.\n");
                continue;
            }

            pilih = Integer.parseInt(input);

            if (pilih == 1) tambah();
            else if (pilih == 2) tampil();
            else if (pilih == 3) sortNama();
            else if (pilih == 4) search();
            else if (pilih == 5) {
                System.out.println("Total Kontak: " + total(0) + "\n");
            }
            else if (pilih == 0) System.out.println("Keluar...\n");
            else System.out.println("ERROR: Pilihan tidak valid.\n");

        } while (pilih != 0);
    }
}
