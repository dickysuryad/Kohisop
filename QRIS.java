class QRIS extends ChannelPembayaran {

    private static final double PERSEN_DISKON = 0.05;   // 5%

    @Override
    public String getNamaChannel() { return "QRIS"; }

    @Override
    public double hitungDiskon(double total) { return total * PERSEN_DISKON; }

    @Override
    public double hitungAdmin() { return 0; }            // tidak ada biaya admin
}