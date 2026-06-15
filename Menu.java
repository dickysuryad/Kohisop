abstract class Menu {
    private String kode;
    private String nama;
    private int harga;
 
    public Menu(String kode, String nama, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }
 
    public String getKode() { 
        return kode; 
    }
    
    public String getNama() { 
        return nama; 
    }

    public int getHarga() { 
        return harga; 
    }
 
    public abstract int getMaxPorsi();
    public abstract String getKategori();
    public abstract String getInfo();
    public abstract double hitungPajak();
}