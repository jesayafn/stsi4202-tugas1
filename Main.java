import java.util.Scanner;

// Kelas Menu untuk merepresentasikan data makanan/minuman
class Menu {
    String nama;
    double harga;
    String kategori;

    // Constructor
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Inisialisasi Data Menu menggunakan Array Initializer
        Menu[] daftarMenu = {
            // Kategori Makanan
            new Menu("Nasi Padang", 25000, "Makanan"),
            new Menu("Ayam Goreng", 20000, "Makanan"),
            new Menu("Sate Ayam",   30000, "Makanan"),
            new Menu("Mie Goreng",  15000, "Makanan"),

            // Kategori Minuman
            new Menu("Es Teh",      5000,  "Minuman"),
            new Menu("Jus Jeruk",   10000, "Minuman"),
            new Menu("Kopi Hitam",  12000, "Minuman"),
            new Menu("Es Campur",   15000, "Minuman")
        };

        // Menampilkan Menu (Dikelompokkan berdasarkan kategori)
        System.out.println("========== RESTORAN JAVA ==========");
        System.out.println("[ KATEGORI MAKANAN ]");
        System.out.println("1. " + daftarMenu[0].nama + " \t- Rp" + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " \t- Rp" + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " \t- Rp" + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " \t- Rp" + daftarMenu[3].harga);
        
        System.out.println("\n[ KATEGORI MINUMAN ]");
        System.out.println("5. " + daftarMenu[4].nama + " \t- Rp" + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " \t- Rp" + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " \t- Rp" + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " \t- Rp" + daftarMenu[7].harga);
        System.out.println("====================================");

        // Proses pemesanan maksimal 4 item, tetapi tanpa menggunakan struktur pengulangan dan kondisi untuk menghentikan input
        System.out.println("\nMasukkan pesanan Anda, maksimal 4 item (format: Nama Menu = Jumlah). Contoh: Nasi Padang = 2");
        System.out.println("\nJika telah selesai, tekan Enter tanpa mengetik apa pun.");

        Boolean next = true;
        String p1 = "", p2 = "", p3 = "", p4 = "";
        System.out.print("Pesanan 1: ");
        p1 = catatMenu(input.nextLine());
        if (p1.isEmpty()) next = false;
        
        if (next) {
            System.out.print("Pesanan 2: ");
            p2 = catatMenu(input.nextLine());
            if (p2.isEmpty()) next = false;
        }
        if (next) {
            System.out.print("Pesanan 3: ");
            p3 = catatMenu(input.nextLine());
            if (p3.isEmpty()) next = false;
        }
        
        if (next) {
            System.out.print("Pesanan 4: ");
            p4 = catatMenu(input.nextLine());
            if (p4.isEmpty()) next = false;
        }


        // Parsing input & menghitung harga
        // Item 1
        if (!p1.isEmpty()) {

            double harga1 = 0, harga2 = 0, harga3 = 0, harga4 = 0; // Inisialisasi harga untuk setiap item
            String nama1 = "", nama2 = "", nama3 = "", nama4 = ""; // Inisialisasi nama untuk setiap item
            int jumlah1 = 0, jumlah2 = 0, jumlah3 = 0, jumlah4 = 0; // Inisialisasi jumlah untuk setiap item
            String kategori1 = "", kategori2 = "", kategori3 = "", kategori4 = ""; // Inisialisasi kategori untuk setiap item
            boolean minumanAda = false; // Flag untuk mengecek apakah ada minuman dalam pesanan
            
            String[] part1 = p1.split(" = ");
            nama1 = part1[0];
            jumlah1 = Integer.parseInt(part1[1]);
            harga1 = cariHarga(nama1, daftarMenu) * jumlah1;
            kategori1 = cariKategori(nama1, daftarMenu);
            if (kategori1.equalsIgnoreCase("Minuman")) {
                minumanAda = true;
            }
            
            // Item 2
            if (!p2.isEmpty()){
                String[] part2 = p2.split(" = ");
                nama2 = part2[0];
                jumlah2 = Integer.parseInt(part2[1]);
                harga2 = cariHarga(nama2, daftarMenu) * jumlah2;
                kategori2 = cariKategori(nama2, daftarMenu);
                if (kategori2.equalsIgnoreCase("Minuman")) {
                    minumanAda = true;
                }
            }
            
            // Item 3
            if (!p3.isEmpty()) {
                String[] part3 = p3.split(" = ");
                nama3 = part3[0];
                jumlah3 = Integer.parseInt(part3[1]);
                harga3 = cariHarga(nama3, daftarMenu) * jumlah3;
                kategori3 = cariKategori(nama3, daftarMenu);
                if (kategori3.equalsIgnoreCase("Minuman")) {
                    minumanAda = true;
                }
            }

            // Item 4
            if (!p4.isEmpty()) {
                String[] part4 = p4.split(" = ");
                nama4 = part4[0];
                jumlah4 = Integer.parseInt(part4[1]);
                harga4 = cariHarga(nama4, daftarMenu) * jumlah4;
                kategori4 = cariKategori(nama4, daftarMenu);
                if (kategori4.equalsIgnoreCase("Minuman")) {
                    minumanAda = true;
                }
            }


            double totalDasar = harga1 + harga2 + harga3 + harga4;

            // Penambahan fitur pajak, biaya pelayanan, dan diskon
            double pajak = totalDasar * 0.10;
            double biayaPelayanan = 20000;
            double diskon = 0;
            String infoPromo = "Tidak ada promo aktif";

            // Cek Diskon 10% jika > 100rb
            if (totalDasar > 100000) {
                diskon = totalDasar * 0.10;
            }

            // Cek Promo Beli 1 Gratis 1 jika > 50rb
            if (totalDasar > 50000 && minumanAda) {
                infoPromo = "Beli 1 Gratis 1 (Kategori Minuman)";
            }

            double totalAkhir = (totalDasar - diskon) + pajak + biayaPelayanan;

            // Mencetak struk pemesanan
            System.out.println("\n\n========= STRUK PEMBAYARAN =========");
            System.out.println(nama1 + " x" + jumlah1 + " \t: Rp" + harga1);
            if (!p2.isEmpty()) {
                System.out.println(nama2 + " x" + jumlah2 + " \t: Rp" + harga2);
            }
            if (!p3.isEmpty()) {
                System.out.println(nama3 + " x" + jumlah3 + " \t: Rp" + harga3);
            }
            if (!p4.isEmpty()) {
                System.out.println(nama4 + " x" + jumlah4 + " \t: Rp" + harga4);
            }
            System.out.println("------------------------------------");
            System.out.println("Total Dasar      : Rp" + totalDasar);
            
            if (diskon > 0) {
                System.out.println("Diskon (10%)     : -Rp" + diskon);
            }
            
            System.out.println("Pajak (10%)      : Rp" + pajak);
            System.out.println("Biaya Pelayanan  : Rp" + biayaPelayanan);
            System.out.println("Penawaran        : " + infoPromo);
            System.out.println("------------------------------------");
            System.out.println("TOTAL AKHIR      : Rp" + totalAkhir);
            System.out.println("====================================");
        }
    }

    // Pencarian harga menu berdasarkan nama menu yang diinputkan
    public static double cariHarga(String nama, Menu[] daftar) {
        if (nama.equalsIgnoreCase(daftar[0].nama)) return daftar[0].harga;
        else if (nama.equalsIgnoreCase(daftar[1].nama)) return daftar[1].harga;
        else if (nama.equalsIgnoreCase(daftar[2].nama)) return daftar[2].harga;
        else if (nama.equalsIgnoreCase(daftar[3].nama)) return daftar[3].harga;
        else if (nama.equalsIgnoreCase(daftar[4].nama)) return daftar[4].harga;
        else if (nama.equalsIgnoreCase(daftar[5].nama)) return daftar[5].harga;
        else if (nama.equalsIgnoreCase(daftar[6].nama)) return daftar[6].harga;
        else if (nama.equalsIgnoreCase(daftar[7].nama)) return daftar[7].harga;
        else return 0;
    }

    public static String cariKategori(String nama, Menu[] daftar) {
        if (nama.equalsIgnoreCase(daftar[0].nama)) return daftar[0].kategori;
        else if (nama.equalsIgnoreCase(daftar[1].nama)) return daftar[1].kategori;
        else if (nama.equalsIgnoreCase(daftar[2].nama)) return daftar[2].kategori;
        else if (nama.equalsIgnoreCase(daftar[3].nama)) return daftar[3].kategori;
        else if (nama.equalsIgnoreCase(daftar[4].nama)) return daftar[4].kategori;
        else if (nama.equalsIgnoreCase(daftar[5].nama)) return daftar[5].kategori;
        else if (nama.equalsIgnoreCase(daftar[6].nama)) return daftar[6].kategori;
        else if (nama.equalsIgnoreCase(daftar[7].nama)) return daftar[7].kategori;
        else return "";
    }

    public static String catatMenu(String data) {
        if (data.isEmpty()) {
            System.out.println("Pesanan sudah selesai. Program akan memproses pesanan yang dimasukkan.");
            return ""; 
        }
    return data;
}
}