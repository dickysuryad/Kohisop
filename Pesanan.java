import java.util.ArrayList;
import java.util.List;

class Pesanan {

    private final List<ItemPesanan> daftarItem = new ArrayList<>();
    private static final int MAX_PER_KAT = 5;

    // ── Tambah item ────────────────────────────────────
    public void tambahItem(Menu menu, int jumlah) {
        daftarItem.add(new ItemPesanan(menu, jumlah));
    }

    // ── Hapus item ─────────────────────────────────────
    public void hapusItem(Menu menu) {
        daftarItem.removeIf(ip -> ip.getMenu().getKode().equalsIgnoreCase(menu.getKode()));
    }

    // ── Cek duplikat ───────────────────────────────────
    public boolean sudahDipesan(String kode) {
        for (ItemPesanan ip : daftarItem)
            if (ip.getMenu().getKode().equalsIgnoreCase(kode))
                return true;
        return false;
    }

    // ── Cek batas per kategori ─────────────────────────
    public boolean kategoriPenuh(String kategori) {
        int count = 0;
        for (ItemPesanan ip : daftarItem)
            if (ip.getMenu().getKategori().equals(kategori))
                count++;
        return count >= MAX_PER_KAT;
    }

    public boolean isEmpty() {
        return daftarItem.isEmpty();
    }

    // ── Getter daftarItem (digunakan oleh TimDapur) ────────────────────────
    public List<ItemPesanan> getDaftarItem() {
        return daftarItem;
    }

    // ── Tabel pesanan saat ini (ditampilkan tiap tambah item) ──
    public void tampilkanPesanan() {
        if (daftarItem.isEmpty()) {
            System.out.println("  (belum ada item)");
            return;
        }
        printTabel(daftarItem);
    }

    public double getGrandTotal() {
        return getTotalHargaSemua() + getTotalPajakSemua();
    }

    public void tampilkanReceipt(String hasilModulLain) {
        System.out.println();
        System.out.println("========= TABEL PEMESANAN KohiSop =========");

        List<ItemPesanan> sorted = new ArrayList<>(daftarItem);
        sorted.sort((a, b) -> a.getMenu().getKategori().compareTo(b.getMenu().getKategori()));
        printTabel(sorted);

        // HITUNG TOTAL PAJAK HARGA
        double totalHarga = getTotalHargaSemua();
        double totalPajak = getTotalPajakSemua();
        double grandTotal = getGrandTotal();

        System.out.println();
        System.out.printf("  %-15s : Rp%10.0f%n", "Total Harga", totalHarga);
        System.out.printf("  %-15s : Rp%10.0f%n", "Total Pajak", totalPajak);
        System.out.printf("  %-15s : Rp%10.0f%n", "Grand Total", grandTotal);

        if (hasilModulLain != null && !hasilModulLain.isBlank()) {
            System.out.println(hasilModulLain);
        }

        System.out.println();
        System.out.println("  Terima kasih dan silakan datang kembali!");
    }

    // TOTAL HARGA SEMUA
    public double getTotalHargaSemua() {
        double total = 0;
        for (ItemPesanan ip : daftarItem) {
            total += ip.getTotalHarga();
        }
        return total;
    }

    // TOTAL PAJAK SEMUA
    public double getTotalPajakSemua() {
        double total = 0;
        for (ItemPesanan ip : daftarItem) {
            total += ip.getTotalPajak();
        }
        return total;
    }

    // PRINT TABEL
    private void printTabel(List<ItemPesanan> items) {

        String garis = "-".repeat(6) + "-".repeat(35) + "-".repeat(12) + "-".repeat(15) + "-".repeat(15)
                + "-".repeat(16);
        System.out.println(garis);
        System.out.printf("| %-6s | %-35s | %-10s | %-8s | %-10s | %-12s |%n",
                "Kode", "Nama", "Harga", "Jumlah", "Total", "Pajak");
        System.out.println(garis);

        String lastKat = "";
        for (ItemPesanan ip : items) {
            Menu m = ip.getMenu();

            if (!m.getKategori().equals(lastKat)) {
                lastKat = m.getKategori();
                System.out.println("[ " + lastKat + " ]");
            }
            // String nama = m.getNama();
            // if (nama.length() > 35) {
            // nama = nama.substring(0, 32) + "...";
            // }
            // hitung total & pajak
            double totalHarga = ip.getTotalHarga();
            double totalPajak = ip.getTotalPajak();

            System.out.printf("| %-6s | %-35s | Rp%8d | %6d | Rp%10.0f | Rp%10.0f |%n",
                    m.getKode(), m.getNama(), m.getHarga(), ip.getJumlah(), totalHarga, totalPajak);
        }

        System.out.println(garis);
    }
}
