class Minuman extends Menu {
    private final int maxPorsi = 3; 
 
    public Minuman(String kode, String nama, int harga) {
        super(kode, nama, harga);
    }
 
    @Override public int    getMaxPorsi() { 
        return maxPorsi; }
    @Override public String getKategori() { 
        return "Minuman"; 
    }
     @Override public double hitungPajak() {
        if (getHarga() < 50) {
            return 0;
        } else if (getHarga() <= 55) {
            return getHarga() * 0.08;
        } else {
            return getHarga() * 0.11;
        }
    }

    @Override public String getInfo() {
        return String.format("[%s] %s — Minuman (maks %d porsi)",
            getKode(), getNama(), maxPorsi);
    }
}