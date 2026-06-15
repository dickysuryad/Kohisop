class Tunai extends ChannelPembayaran {

    @Override
    public String getNamaChannel() { return "Tunai"; }

    @Override
    public double hitungDiskon(double total) { return 0; }   // tidak ada diskon

    @Override
    public double hitungAdmin() { return 0; }                // tidak ada biaya admin
}
