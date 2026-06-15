class Makanan extends Menu {
    private final int maxPorsi = 2;
 
    public Makanan(String kode, String nama, int harga) {
        super(kode, nama, harga);
    }
 
    @Override public int    getMaxPorsi() { 
        return maxPorsi; 
    }
    @Override public String getKategori() { 
        return "Makanan"; 
    }
     @Override public double hitungPajak() {
        if (getHarga() > 50) {
            return getHarga() * 0.08;
        } else {
            return getHarga() * 0.11;
        }
    }
    @Override public String getInfo() {
        return String.format("[%s] %s — Makanan (maks %d porsi)",
            getKode(), getNama(), maxPorsi);
    }
}