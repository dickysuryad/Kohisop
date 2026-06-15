public class Member {

    private String kodeMember;
    private String nama;
    private int poin;

    public Member(String kodeMember, String nama) {
        this.kodeMember = kodeMember;
        this.nama = nama;
        this.poin = 0;
    }

    public String getKodeMember() {
        return kodeMember;
    }

    public String getNama() {
        return nama;
    }

    public int getPoin() {
        return poin;
    }

    public void tambahPoin(int poinBaru) {
        this.poin += poinBaru;
    }


    public void tambahPoin(double totalBayar) {
        int poinDidapat = (int) (totalBayar / 10);
        
        if (this.kodeMember.toUpperCase().contains("A")) {
            poinDidapat *= 2;
        }
        
        this.poin += poinDidapat;
    }

    public void pakaiPoin(int jumlahPoin) {
        if (this.poin >= jumlahPoin) {
            this.poin -= jumlahPoin;
        }
    }
}