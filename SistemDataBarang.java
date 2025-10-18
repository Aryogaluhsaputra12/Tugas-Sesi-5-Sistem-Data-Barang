import java.util.ArrayList;
import java.util.Scanner;

class Barang {
    String nama;
    double harga;
    int stok;

    Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
}

public class SistemDataBarang {
    static ArrayList<Barang> daftarBarang = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // --- Contoh penggunaan otomatis ---
        System.out.println("=== DEMO SISTEM DATA BARANG TOKO ===");

        // Tambah barang
        tambahBarang("Pensil", 2000, 50);
        tambahBarang("Buku Tulis", 5000, 30);
        tambahBarang("Penghapus", 1500, 40);

        System.out.println("\nData awal:");
        tampilkanData();

        // Ubah stok barang
        ubahStok(1, 25); // ubah stok buku tulis jadi 25

        System.out.println("\nSetelah ubah stok Buku Tulis:");
        tampilkanData();

        // Hapus barang
        hapusBarang(0); // hapus barang pertama (Pensil)

        System.out.println("\nSetelah hapus barang pertama:");
        tampilkanData();

        // --- Mode interaktif pengguna ---
        System.out.println("\nSekarang Anda bisa mencoba fitur manual:");
        menuUtama();
    }

    static void menuUtama() {
        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Ubah Stok");
            System.out.println("3. Hapus Barang");
            System.out.println("4. Tampilkan Semua Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    menuTambahBarang();
                    break;
                case 2:
                    menuUbahStok();
                    break;
                case 3:
                    menuHapusBarang();
                    break;
                case 4:
                    tampilkanData();
                    break;
                case 5:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }

    // ===== FUNGSI CRUD =====
    static void tambahBarang(String nama, double harga, int stok) {
        daftarBarang.add(new Barang(nama, harga, stok));
    }

    static void menuTambahBarang() {
        System.out.print("Masukkan nama barang: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();
        System.out.print("Masukkan stok barang: ");
        int stok = input.nextInt();

        tambahBarang(nama, harga, stok);
        System.out.println("Barang berhasil ditambahkan!");
    }

    static void ubahStok(int index, int stokBaru) {
        if (index >= 0 && index < daftarBarang.size()) {
            daftarBarang.get(index).stok = stokBaru;
        }
    }

    static void menuUbahStok() {
        tampilkanData();
        System.out.print("Masukkan nomor barang yang ingin diubah stoknya: ");
        int index = input.nextInt() - 1;
        System.out.print("Masukkan stok baru: ");
        int stokBaru = input.nextInt();

        if (index >= 0 && index < daftarBarang.size()) {
            ubahStok(index, stokBaru);
            System.out.println("Stok berhasil diubah!");
        } else {
            System.out.println("Nomor barang tidak ditemukan!");
        }
    }

    static void hapusBarang(int index) {
        if (index >= 0 && index < daftarBarang.size()) {
            daftarBarang.remove(index);
        }
    }

    static void menuHapusBarang() {
        tampilkanData();
        System.out.print("Masukkan nomor barang yang ingin dihapus: ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < daftarBarang.size()) {
            hapusBarang(index);
            System.out.println("Barang berhasil dihapus!");
        } else {
            System.out.println("Nomor barang tidak ditemukan!");
        }
    }

    static void tampilkanData() {
        if (daftarBarang.isEmpty()) {
            System.out.println("Belum ada data barang!");
        } else {
            System.out.println("\n=== DAFTAR BARANG TOKO ===");
            for (int i = 0; i < daftarBarang.size(); i++) {
                Barang b = daftarBarang.get(i);
                System.out.println((i + 1) + ". " + b.nama + " | Harga: Rp" + b.harga + " | Stok: " + b.stok);
            }
        }
    }
}
