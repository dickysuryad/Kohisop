import java.util.ArrayList;
import java.util.Random;

public class MembershipDatabase {

    private ArrayList<Member> daftarMember = new ArrayList<>();

    public String generateKodeMember() {

        String karakter = "ABCDEF0123456789";

        Random random = new Random();

        StringBuilder kode = new StringBuilder();

        for (int i = 0; i < 6; i++) {

            kode.append(
                    karakter.charAt(
                            random.nextInt(
                                    karakter.length())));
        }

        return kode.toString();
    }

    public Member buatMemberBaru(
            String nama) {

        String kode = generateKodeMember();

        Member member = new Member(kode, nama);

        daftarMember.add(member);

        return member;
    }

    public Member cariMember(
            String kodeMember) {

        for (Member member : daftarMember) {

            if (member.getKodeMember()
                    .equalsIgnoreCase(
                            kodeMember)) {

                return member;
            }
        }

        return null;
    }

    public ArrayList<Member> getDaftarMember() {

        return daftarMember;
    }
}