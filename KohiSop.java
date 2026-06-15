import java.util.Scanner;

public class KohiSop {

    static final Menu[] SEMUA_MENU = {
            new Minuman("E1", "Caffe Americano", 37),
            new Minuman("E2", "Caffe Latte", 46),
            new Minuman("E3", "Cappuccino", 46),
            new Minuman("E4", "Caffe Mocha", 55),
            new Minuman("E5", "Caramel Macchiato", 59),
            new Minuman("B1", "Freshly Brewed Coffee", 23),
            new Minuman("B2", "Vanilla Sweet Cream Cold Brew", 50),
            new Minuman("B3", "Cold Brew", 44),

            new Makanan("M1", "Petemania Pizza", 112),
            new Makanan("M2", "Mie Rebus Super Mario", 35),
            new Makanan("M3", "Ayam Bakar Goreng Rebus Spesial", 72),
            new Makanan("M4", "Soto Kambing Iga Guling", 124),
            new Makanan("S1", "Singkong Bakar A La Carte", 17),
            new Makanan("S2", "Ubi Cilembu Bakar Arang", 58),
            new Makanan("S3", "Tempe Mendoan", 18),
            new Makanan("S4", "Tahu Bakso Extra Telur", 28),
    };

    static final Scanner sc = new Scanner(System.in);

    static MembershipDatabase database    = new MembershipDatabase();
    static TimDapur           timDapur    = new TimDapur();
    static int                nomorPelanggan = 0;

    static Menu cariMenu(String kode) {
        for (Menu m : SEMUA_MENU)
            if (m.getKode().equalsIgnoreCase(kode))
                return m;
        return null;
    }

    static void tampilkanDaftarMenu() {
        System.out.println();
        System.out.println("====== Selamat Datang di KohiSop ======");

        String garisTabel = "-".repeat(8) + "-".repeat(35) + "-".repeat(12) + "-".repeat(15);
        System.out.println(garisTabel);
        System.out.printf("| %-4s | %-35s | %-10s | %-8s | %n", "Kode", "Nama", "Kategori", "Harga");
        System.out.println(garisTabel);
        String lastKat = "";
        for (Menu m : SEMUA_MENU) {
            if (!m.getKategori().equals(lastKat)) {
                lastKat = m.getKategori();
                System.out.println("[ " + lastKat + " ]");
            }
            System.out.printf("| %-4s | %-35s | %-8s | %6d    |%n",
                    m.getKode(), m.getNama(), m.getKategori(), m.getHarga());
        }
        System.out.println(garisTabel);
        System.out.println("  Ketik kode menu untuk memesan, atau 'CC' untuk batal.");
        System.out.println("  Maks. 5 item per kategori.");
    }

    static int inputJumlah(Menu menu) {
        int max = menu.getMaxPorsi();
        while (true) {
            System.out.print("Jumlah " + menu.getNama() + " (Max " + max + ", Enter = 1, S = lewati, CC = batal): ");
            String jumlah = sc.nextLine();

            if (jumlah.equalsIgnoreCase("CC")) {
                System.out.println(" Pesanan dibatalkan. Sampai jumpa!");
                return -1;
            }
            if (jumlah.isEmpty())
                return 1;

            if (jumlah.equalsIgnoreCase("S") || jumlah.equals("0")) {
                System.out.println("Item dilewati.");
                return 0;
            }
            try {
                int n = Integer.parseInt(jumlah);
                if (n >= 1 && n <= max)
                    return n;
                System.out.printf("ERROR: Jumlah harus antara 1 dan %d.%n", max);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Input tidak valid. Masukkan angka, S, atau CC.");
            }
        }
    }

    static boolean loopPemesanan(Pesanan pesanan) {
        tampilkanDaftarMenu();

        while (true) {
            System.out.print("\n  Kode menu: ");
            String kodeInput = sc.nextLine();

            if (kodeInput.equalsIgnoreCase("CC")) {
                System.out.println("Pesanan dibatalkan. Sampai jumpa!");
                return false;
            }

            if (kodeInput.isEmpty()) {
                System.out.println("  ERROR: Kode tidak boleh kosong.");
                continue;
            }

            Menu menu = cariMenu(kodeInput);
            if (menu == null) {
                System.out.println("  ERROR: Kode '" + kodeInput + "' tidak dikenali.");
                continue;
            }

            if (pesanan.sudahDipesan(menu.getKode())) {
                System.out.println("  ERROR: " + menu.getNama() + " sudah ada di pesanan.");
                continue;
            }

            if (pesanan.kategoriPenuh(menu.getKategori())) {
                System.out.println("  ERROR: Batas 5 item untuk " + menu.getKategori() + " sudah tercapai.");
                continue;
            }

            int jumlah = inputJumlah(menu);
            if (jumlah == -1) return false; 
            if (jumlah == 0) continue; 

            pesanan.tambahItem(menu, jumlah);
            System.out.println(menu.getNama() + " x" + jumlah + " ditambahkan.");

            System.out.println();
            System.out.println("Pesanan saat ini:");
            pesanan.tampilkanPesanan();

            String lagi;
            while (true) {
                System.out.print("\n  Tambah item lagi? (Y/T): ");
                lagi = sc.nextLine();
                if (lagi.equalsIgnoreCase("Y") || lagi.equalsIgnoreCase("T")) {
                    break;
                }
                System.out.println("ERROR: Input harus Y atau T!");
            }

            if (lagi.equalsIgnoreCase("T")) {
                break;
            }
        }

        return !pesanan.isEmpty();
    }

    public static void main(String[] args) {

        while (true) {
            Pesanan pesanan = new Pesanan();

            if (!loopPemesanan(pesanan)) return;

            System.out.println("\n=== MEMBERSHIP ===");
            String jawab;

            while (true) {
                System.out.print("Sudah terdaftar sebagai member? (Y/T): ");
                jawab = sc.nextLine();

                if (jawab.equalsIgnoreCase("Y") || jawab.equalsIgnoreCase("T")) {
                    break;
                }
                System.out.println("ERROR: Input harus Y atau T!");
            }

            Member member = null;

            if (jawab.equalsIgnoreCase("Y")) {
                System.out.print("Masukkan kode member: ");
                String kode = sc.nextLine();

                member = database.cariMember(kode);

                if (member == null) {
                    System.out.println("Member tidak ditemukan! Dibuatkan akun member secara otomatis.");
                    System.out.print("Masukkan nama: ");
                    String nama = sc.nextLine();
                    member = database.buatMemberBaru(nama);
                }
            } else {
                System.out.print("Masukkan nama: ");
                String nama = sc.nextLine();
                member = database.buatMemberBaru(nama);
                System.out.println("Member baru berhasil dibuat!");
            }

            System.out.println("\n=== DATA MEMBER ===");
            System.out.println("Kode Member : " + member.getKodeMember());
            System.out.println("Nama        : " + member.getNama());
            System.out.println("Poin Awal   : " + member.getPoin());

            ChannelPembayaran channel = ChannelPembayaran.inputChannel(sc, pesanan.getGrandTotal());
            double totalBayar = channel.hitungTotalBayar(pesanan.getGrandTotal());

            System.out.println("\n  ======== Pilih Mata Uang Pembayaran ========");
            System.out.println("  IDR  - Kurs: x1");
            System.out.println("  USD  - 1 USD = 15 IDR");
            System.out.println("  JPY  - 10 JPY = 1 IDR");
            System.out.println("  MYR  - 1 MYR = 4 IDR");
            System.out.println("  EUR  - 1 EUR = 14 IDR");

            String mataUangInput = "";

            while (true) {
                System.out.print("\n  Pilih mata uang (IDR/USD/JPY/MYR/EUR): ");
                mataUangInput = sc.nextLine().trim().toUpperCase();

                if (mataUangInput.equalsIgnoreCase("CC")) {
                    System.out.println("  Pemilihan mata uang dibatalkan, default IDR.");
                    mataUangInput = "IDR";
                    break;
                }

                if (mataUangInput.isEmpty()) {
                    System.out.println("  ERROR: Input tidak boleh kosong.");
                    continue;
                }

                if (mataUangInput.equals("IDR") || mataUangInput.equals("USD") || 
                    mataUangInput.equals("JPY") || mataUangInput.equals("MYR") || 
                    mataUangInput.equals("EUR")) {
                    break;
                } else {
                    System.out.println("  ERROR: Mata uang tidak dikenali.");
                }
            }

            // Memanggil string nama mata uang agar tidak error symbol
            String namaMataUang = MataUangPembayaran.getNamaMataUang(mataUangInput);

            int poinAwal = member.getPoin();
            int poinTerpakai = 0;
            double diskonPoin = 0;

            if (namaMataUang.equals("IDR") && poinAwal > 0) {
                System.out.println("\nAnda memiliki " + poinAwal + " poin.");
                System.out.print("Gunakan poin untuk memotong tagihan? (1 Poin = 2 IDR) (Y/T): ");
                String pakaiPoin = sc.nextLine();

                if (pakaiPoin.equalsIgnoreCase("Y")) {
                    double maksimalDiskonPoin = poinAwal * 2.0;

                    if (maksimalDiskonPoin >= totalBayar) {
                        diskonPoin = totalBayar;
                        poinTerpakai = (int) Math.ceil(totalBayar / 2.0); 
                    } else {
                        diskonPoin = maksimalDiskonPoin;
                        poinTerpakai = poinAwal; 
                    }

                    totalBayar -= diskonPoin;
                    member.pakaiPoin(poinTerpakai);
                    System.out.printf("Berhasil pakai %d Poin. Potongan: Rp%.0f%n", poinTerpakai, diskonPoin);
                }
            } else if (!namaMataUang.equals("IDR") && poinAwal > 0) {
                System.out.println("\n(INFO: Pemotongan poin hanya berlaku untuk transaksi mata uang IDR. Poin Anda tetap aman).");
            }

            double hasilKonversi = MataUangPembayaran.hitungKonversi(mataUangInput, totalBayar);
            String nilaiStr = namaMataUang.equals("IDR") ? String.format("%.0f", hasilKonversi) : String.format("%,.2f", hasilKonversi);
            String barisMataUang = String.format("%n  KONVERSI MATA UANG%n  %-15s : %s%n  %-15s : %s%n", 
                    "Mata Uang", namaMataUang, "Nilai", nilaiStr);

            int poinSisa = member.getPoin();
            member.tambahPoin(totalBayar); 
            int poinBaru = member.getPoin() - poinSisa;

            double totalSebelumPajak = pesanan.getTotalHargaSemua();
            double konversiSebelum = MataUangPembayaran.hitungKonversi(mataUangInput, totalSebelumPajak);
            String nilaiSblmStr = namaMataUang.equals("IDR") ? String.format("%.0f", konversiSebelum) : String.format("%,.2f", konversiSebelum);

            String hasilModulLain = "";
            hasilModulLain += "\n  INFORMASI MATA UANG\n";
            hasilModulLain += "  ----------------------------------------\n";
            hasilModulLain += String.format("  %-25s : %s %s%n", "Tagihan Awal (Sblm Pajak)", namaMataUang, nilaiSblmStr);
            
            hasilModulLain += channel.getRingkasanReceipt(pesanan.getGrandTotal());
            
            if (diskonPoin > 0) {
                hasilModulLain += String.format("  %-15s : Rp%10.0f%n", "Potongan Poin", diskonPoin);
            }
            
            hasilModulLain += barisMataUang;
            
            hasilModulLain += "\n  INFORMASI POIN MEMBER\n";
            hasilModulLain += "  ----------------------------------------\n";
            hasilModulLain += String.format("  %-15s : %d Poin%n", "Poin Awal", poinAwal);
            hasilModulLain += String.format("  %-15s : %d Poin%n", "Poin Terpakai", poinTerpakai);
            hasilModulLain += String.format("  %-15s : %d Poin%n", "Poin Baru", poinBaru);
            
            if (member.getKodeMember().toUpperCase().contains("A")) {
                hasilModulLain += "  (INFO: Anda mendapat POIN GANDA karena kode member mengandung 'A')\n";
            }
            
            hasilModulLain += String.format("  %-15s : %d Poin%n", "Total Poin Akhir", member.getPoin());

            pesanan.tampilkanReceipt(hasilModulLain);

            nomorPelanggan++;
            timDapur.tambahPesanan(pesanan, nomorPelanggan);

            if (timDapur.saatnyaProses()) {
                timDapur.prosesSemuaPesanan();
                timDapur.resetAntrian();
            }

            String lanjut;
            while (true) {
                System.out.print("\nPelanggan berikutnya? (Y/T): ");
                lanjut = sc.nextLine();
                if (lanjut.equalsIgnoreCase("Y") || lanjut.equalsIgnoreCase("T")) {
                    break;
                }
                System.out.println("ERROR: Input harus Y atau T!");
            }

            if (lanjut.equalsIgnoreCase("T")) {
                System.out.println("\nTerima kasih. Program selesai.");
                break;
            }
        }
    }
}