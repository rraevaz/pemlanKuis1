import java.util.Scanner;

public class Sepigoo {

    // Harga layanan per kg
    private static final int HARGA_SPA = 8000;
    private static final int HARGA_POTONG_KUKU = 6000;
    private static final int HARGA_GROOMING = 10000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input Nama Sapi
        String namaSapi;
        while (true) {
            namaSapi = scanner.nextLine();
            if (namaSapi.matches("[a-zA-Z]+")) {
                break;
            } else {
                System.out.println("Mooo! Nama sapi harus pakai huruf, bukan angka atau simbol!");
            }
        }

        // Input Berat Sapi
        int beratSapi;
        while (true) {
            try {
                beratSapi = Integer.parseInt(scanner.nextLine());
                if (beratSapi >= 1 && beratSapi <= 80) {
                    break;
                } else {
                    System.out.println("Sapi astral? Masukkan berat yang valid dulu, bestie!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Sapi astral? Masukkan berat yang valid dulu, bestie!");
            }
        }

        // Input Jenis Layanan
        String jenisLayanan;
        while (true) {
            jenisLayanan = scanner.nextLine();
            if (jenisLayanan.equals("spa") || jenisLayanan.equals("potong_kuku") || jenisLayanan.equals("grooming")) {
                break;
            } else {
                System.out.println("Pilih spa, potong_kuku, atau grooming! Sapi kamu mau dirawat apa, sih?");
            }
        }

        // Input Kelas Layanan
        String kelasLayanan;
        while (true) {
            kelasLayanan = scanner.nextLine();
            if (kelasLayanan.equals("reguler") || kelasLayanan.equals("vip")) {
                break;
            } else {
                System.out.println("Pilih reguler atau vip! Sapi kamu mau treatment sultan atau biasa aja?");
            }
        }

        // Hitung biaya
        hitungDanCetakStruk(namaSapi, beratSapi, jenisLayanan, kelasLayanan);

        scanner.close();
    }

    private static void hitungDanCetakStruk(String namaSapi, int berat, String layanan, String kelas) {
        // Harga per kg
        int hargaPerKg;
        switch (layanan) {
            case "spa":
                hargaPerKg = HARGA_SPA;
                break;
            case "potong_kuku":
                hargaPerKg = HARGA_POTONG_KUKU;
                break;
            case "grooming":
                hargaPerKg = HARGA_GROOMING;
                break;
            default:
                hargaPerKg = 0;
        }

        // Biaya Dasar
        double biayaDasar = berat * hargaPerKg;

        // Diskon Berat (jika > 30 kg)
        double diskon = 0;
        if (berat > 30) {
            diskon = biayaDasar * 0.10;
        }

        // Biaya Tambahan VIP
        double tambahanVip = 0;
        if (kelas.equals("vip")) {
            tambahanVip = biayaDasar * 0.20;
        }

        // Subtotal
        double subtotal = biayaDasar - diskon + tambahanVip;

        // Pajak 8%
        double pajak = subtotal * 0.08;

        // Total Biaya (sebelum pengecekan sapi spesial)
        double totalBiaya = subtotal + pajak;

        // Cek nama sapi spesial
        boolean sapiSpesial = namaSapi.equals("Moo") || namaSapi.equals("Mooo") || namaSapi.equals("Moooo");

        if (sapiSpesial) {
            totalBiaya = 0;
        }

        // Cetak struk
        System.out.println("====== NOTA KLINIK SAPI ============");
        System.out.println();
        System.out.println("Nama Sapi: " + namaSapi);
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Jenis Layanan: " + layanan);
        System.out.println("Kelas: " + kelas);
        System.out.printf("Biaya Dasar: Rp %.1f\n", biayaDasar);
        System.out.printf("Diskon: Rp %.1f\n", diskon);
        System.out.printf("Biaya Tambahan VIP: Rp %.1f\n", tambahanVip);
        System.out.printf("Subtotal: Rp %.1f\n", subtotal);
        System.out.printf("Pajak: Rp %.1f\n", pajak);
        System.out.printf("Total Biaya: Rp %.1f\n", totalBiaya);
        System.out.println();
        if (sapiSpesial) {
            System.out.println("Terima kasih, " + namaSapi + " ! Sapi spesial memang beda perlakuan~");
        } else {
            System.out.println("Terima kasih, " + namaSapi + " ! Semoga sapinya makin glow up.");
        }
    }
}