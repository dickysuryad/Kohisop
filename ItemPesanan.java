class ItemPesanan {
    private final Menu menu;
    private int jumlah;
 
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu   = menu;
        this.jumlah = jumlah;
    }
 
    public Menu getMenu() { 
        return menu; 
    }
    public int  getJumlah() { 
        return jumlah; 
    }
    public void setJumlah(int jumlah) { 
        this.jumlah = jumlah; 
    }
    public double getTotalHarga() {
        return menu.getHarga() * jumlah;
    }
    public double getTotalPajak() {
        return menu.hitungPajak() * jumlah;
    }
}