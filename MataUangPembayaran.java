public class MataUangPembayaran {

    private static MataUang getMataUang(String input) {
        if (input == null) return new IDR();
        switch (input) {
            case "USD": return new USD();
            case "JPY": return new JPY();
            case "MYR": return new MYR();
            case "EUR": return new EUR();
            default:    return new IDR();
        }
    }

    public static double hitungKonversi(String input, double totalIDR) {
        return getMataUang(input).konversi(totalIDR);
    }

    public static String getNamaMataUang(String input) {
        return getMataUang(input).getNama();
    }

    static void tampilMataUang() {
        System.out.println("\n  ======== Pilih Mata Uang Pembayaran ========");
        System.out.println("  IDR  - Kurs: x1");
        System.out.println("  USD  - 1 USD = 15 IDR");
        System.out.println("  JPY  - 10 JPY = 1 IDR");
        System.out.println("  MYR  - 1 MYR = 4 IDR");
        System.out.println("  EUR  - 1 EUR = 14 IDR");
    }
}

abstract class MataUang {
    protected String nama;
    public MataUang(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public abstract double konversi(double idr);
    public abstract String getInfoKurs();
}

class IDR extends MataUang {
    public IDR() { super("IDR"); }
    public double konversi(double idr) { return idr; }
    public String getInfoKurs() { return "Kurs: x1"; }
}

class USD extends MataUang {
    public USD() { super("USD"); }
    public double konversi(double idr) { return idr / 15; }
    public String getInfoKurs() { return "1 USD = 15 IDR"; }
}

class JPY extends MataUang {
    public JPY() { super("JPY"); }
    public double konversi(double idr) { return idr * 10; }
    public String getInfoKurs() { return "10 JPY = 1 IDR"; }
}

class MYR extends MataUang {
    public MYR() { super("MYR"); }
    public double konversi(double idr) { return idr / 4; }
    public String getInfoKurs() { return "1 MYR = 4 IDR"; }
}

class EUR extends MataUang {
    public EUR() { super("EUR"); }
    public double konversi(double idr) { return idr / 14; }
    public String getInfoKurs() { return "1 EUR = 14 IDR"; }
}