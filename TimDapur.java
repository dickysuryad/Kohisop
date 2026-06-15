import java.util.PriorityQueue;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Comparator;

public class TimDapur {

    private static class EntriDapur {
        final int    nomorPelanggan;
        final String namaItem;
        final int    harga;
        final int    jumlah;

        EntriDapur(int nomorPelanggan, String namaItem, int harga, int jumlah) {
            this.nomorPelanggan = nomorPelanggan;
            this.namaItem       = namaItem;
            this.harga          = harga;
            this.jumlah         = jumlah;
        }
    }

    private final Stack<EntriDapur> stackMinuman = new Stack<>();

    private final PriorityQueue<EntriDapur> queueMakanan = new PriorityQueue<>(
        Comparator.comparingInt((EntriDapur e) -> e.harga).reversed()
                  .thenComparingInt(e -> e.nomorPelanggan)
    );

    private int jumlahPelanggan = 0;

    public void tambahPesanan(Pesanan pesanan, int nomorPelanggan) {
        this.jumlahPelanggan = nomorPelanggan;

        for (ItemPesanan ip : pesanan.getDaftarItem()) {
            Menu menu = ip.getMenu();

            EntriDapur entri = new EntriDapur(
                nomorPelanggan,
                menu.getNama(),
                menu.getHarga(),
                ip.getJumlah()
            );

            if (menu.getKategori().equalsIgnoreCase("Minuman")) {
                stackMinuman.push(entri);
            } else {
                queueMakanan.offer(entri);
            }
        }
    }

    public void prosesSemuaPesanan() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║          PROSES PESANAN TIM DAPUR — KohiSop                  ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf ("║  Total pelanggan yang telah dilayani : %-4d                  ║%n",
                           jumlahPelanggan);
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        tampilkanAntrianMakanan();
        tampilkanAntrianMinuman();
    }

    private void tampilkanAntrianMakanan() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │  TIM MAKANAN  -  Prioritas Pesanan Berdasarkan Harga        │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");

        if (queueMakanan.isEmpty()) {
            System.out.println("  (Tidak ada pesanan makanan)");
            return;
        }

        ArrayList<EntriDapur> sementara = new ArrayList<>(queueMakanan);
        sementara.sort(
            Comparator.comparingInt((EntriDapur e) -> e.harga).reversed()
                      .thenComparingInt(e -> e.nomorPelanggan)
        );

        String garis = "  " + "-".repeat(68);
        System.out.println(garis);
        System.out.printf("  | %-4s | %-6s | %-33s | %-6s | %-5s |%n",
                          "No.", "Plgn", "Nama Makanan", "Harga", "Jml");
        System.out.println(garis);

        int urutan = 1;
        for (EntriDapur e : sementara) {
            System.out.printf("  | %-4d | %-6d | %-33s | Rp%-4d | %-5d |%n",
                              urutan++, e.nomorPelanggan, e.namaItem, e.harga, e.jumlah);
        }
        System.out.println(garis);
        System.out.printf("  Total item makanan dalam antrian: %d%n", sementara.size());
    }

    /** Tampilkan urutan proses minuman (Stack — Last-Ordered-First-Served). */
    private void tampilkanAntrianMinuman() {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────────────────────┐");
        System.out.println("  │  TIM MINUMAN  -  Pesanan Terakhir Diproses Lebih Dulu       │");
        System.out.println("  └─────────────────────────────────────────────────────────────┘");

        if (stackMinuman.isEmpty()) {
            System.out.println("  (Tidak ada pesanan minuman)");
            return;
        }

        ArrayList<EntriDapur> sementara = new ArrayList<>(stackMinuman);
        java.util.Collections.reverse(sementara);

        String garis = "  " + "-".repeat(68);
        System.out.println(garis);
        System.out.printf("  | %-4s | %-6s | %-33s | %-6s | %-5s |%n",
                          "No.", "Plgn", "Nama Minuman", "Harga", "Jml");
        System.out.println(garis);

        int urutan = 1;
        for (EntriDapur e : sementara) {
            System.out.printf("  | %-4d | %-6d | %-33s | Rp%-4d | %-5d |%n",
                              urutan++, e.nomorPelanggan, e.namaItem, e.harga, e.jumlah);
        }
        System.out.println(garis);
        System.out.printf("  Total item minuman dalam antrian: %d%n", sementara.size());
        System.out.println();
    }

    public boolean saatnyaProses() {
        return jumlahPelanggan > 0 && jumlahPelanggan % 3 == 0;
    }

    public void resetAntrian() {
        stackMinuman.clear();
        queueMakanan.clear();
        System.out.println("  [Tim Dapur] Antrian telah direset untuk batch pelanggan berikutnya.");
    }
}
