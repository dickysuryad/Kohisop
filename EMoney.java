class EMoney extends ChannelPembayaran {

    private static final double PERSEN_DISKON = 0.07;   // 7%
    private static final double BIAYA_ADMIN   = 20;

    @Override
    public String getNamaChannel() { return "eMoney"; }

    @Override
    public double hitungDiskon(double total) { return total * PERSEN_DISKON; }

    @Override
    public double hitungAdmin() { return BIAYA_ADMIN; }
}