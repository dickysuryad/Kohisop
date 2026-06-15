import java.util.Scanner;

abstract class ChannelPembayaran {

    public abstract String getNamaChannel();

    public abstract double hitungDiskon(double total);

    public abstract double hitungAdmin();

    public double hitungTotalBayar(double total) {
        return total - hitungDiskon(total) + hitungAdmin();
    }

    public String getRingkasanReceipt(double total) {
        double diskon = hitungDiskon(total);
        double admin = hitungAdmin();
        double totalBayar = hitungTotalBayar(total);

        String hasil = "";

        hasil += "\n  PEMBAYARAN\n";
        hasil += "  ----------------------------------------\n";

        hasil += String.format("  %-15s : %s%n", "Channel", getNamaChannel());

        if (diskon > 0)
            hasil += String.format("  %-15s : Rp%10.0f%n", "Diskon", diskon);

        if (admin > 0)
            hasil += String.format("  %-15s : Rp%10.0f%n", "Biaya Admin", admin);

        hasil += String.format("  %-15s : Rp%10.0f%n", "Total Bayar", totalBayar);

        return hasil;
    }

    public static ChannelPembayaran inputChannel(Scanner sc, double total) {
        while (true) {
            System.out.println("\n ======== Pilih Channel Pembayaran ========");
            System.out.println("  1. Tunai   - tidak ada diskon");
            System.out.println("  2. QRIS    - diskon 5%");
            System.out.println("  3. eMoney  - diskon 7%, biaya admin Rp20");
            System.out.print("  Pilihan (1/2/3): ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("ERROR: Input angka!");
                continue;
            }

            if (pilih == 1) {
                return new Tunai();
            }

            else if (pilih == 2 || pilih == 3) {
                ChannelPembayaran cp = (pilih == 2) ? new QRIS() : new EMoney();

                while (true) {
                    System.out.print("Masukkan saldo: ");
                    try {
                        double saldo = Double.parseDouble(sc.nextLine());

                        if (saldo < cp.hitungTotalBayar(total)) {
                            System.out.println("ERROR: Saldo tidak cukup!");
                            break;
                        }

                        return cp;

                    } catch (Exception e) {
                        System.out.println("ERROR: Input saldo salah!");
                    }
                }
            } else {
                System.out.println("ERROR: Pilihan tidak valid!");
            }
        }
    }
}
