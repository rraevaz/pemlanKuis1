import java.util.Scanner;
import java.util.ArrayList;

abstract class Vehicle {
    private String kode;
    private String nama;
    private int sewaPerHari;
    private boolean status;

    public Vehicle(String kode, String nama, int sewaPerHari) {
        this.kode = kode;
        this.nama = nama;
        this.sewaPerHari = sewaPerHari;
        this.status = true;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public int getSewaPerHari() { return sewaPerHari; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }

    public abstract String getTipe();
    public abstract int hitungSewa(int hari, boolean promo);

    public String statusKendaraan() {
        return status ? "TERSEDIA" : "DISEWA";
    }

    public void detailKode() {
        System.out.println(kode + " | " + getTipe() + " | " + nama + " | harga: " + sewaPerHari + " | status: " + statusKendaraan());
    }
}

class Car extends Vehicle {
    private static final int potonganC = 20000;

    public Car(String kode, String nama, int sewaPerHari) {
        super(kode, nama, sewaPerHari);
    }

    @Override
    public String getTipe() { return "CAR"; }

    @Override
    public int hitungSewa(int hari, boolean promo) {
        int total = getSewaPerHari() * hari;
        if (promo) total = Math.max(0, total - potonganC);
        return total;
    }
}

class Bike extends Vehicle {
    private static final int potonganB = 10000;

    public Bike(String kode, String nama, int sewaPerHari) {
        super(kode, nama, sewaPerHari);
    }

    @Override
    public String getTipe() { return "BIKE"; }

    @Override
    public int hitungSewa(int hari, boolean promo) {
        int total = getSewaPerHari() * hari;
        if (promo) total = Math.max(0, total - potonganB);
        return total;
    }
}

public class Rental {
    private ArrayList<Vehicle> daftarKendaraan;

    public Rental() {
        daftarKendaraan = new ArrayList<>();
    }

    private int cariIndexByKode(String kode) {
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            if (daftarKendaraan.get(i).getKode().equals(kode)) return i;
        }
        return -1;
    }

    private Vehicle cariKendaraanByKode(String kode) {
        int index = cariIndexByKode(kode);
        return index != -1 ? daftarKendaraan.get(index) : null;
    }

    private boolean isKodeExist(String kode) {
        return cariIndexByKode(kode) != -1;
    }

    public void addVehicle(String tipe, String kode, String nama, int harga) {
        if (isKodeExist(kode)) {
            System.out.println("Kendaraan sudah terdaftar");
            return;
        }
        Vehicle kendaraan = tipe.equals("CAR") ? new Car(kode, nama, harga) : new Bike(kode, nama, harga);
        daftarKendaraan.add(kendaraan);
        System.out.println(tipe + " " + kode + " berhasil ditambahkan");
    }

    public void rentVehicle(String kode, int hari, boolean promo) {
        Vehicle kendaraan = cariKendaraanByKode(kode);
        if (kendaraan == null) {
            System.out.println("Kendaraan tidak ditemukan");
            return;
        }
        if (!kendaraan.isStatus()) {
            System.out.println("Kendaraan sedang disewa");
            return;
        }
        int total = kendaraan.hitungSewa(hari, promo);
        kendaraan.setStatus(false);
        System.out.println("Total sewa " + kode + ": " + total);
    }

    public void returnVehicle(String kode) {
        Vehicle kendaraan = cariKendaraanByKode(kode);
        if (kendaraan == null) {
            System.out.println("Kendaraan tidak ditemukan");
            return;
        }
        if (kendaraan.isStatus()) {
            System.out.println("Kendaraan belum disewa");
            return;
        }
        kendaraan.setStatus(true);
        System.out.println(kode + " berhasil dikembalikan");
    }

    public void detailVehicle(String kode) {
        Vehicle kendaraan = cariKendaraanByKode(kode);
        if (kendaraan == null) {
            System.out.println("Kendaraan tidak ditemukan");
            return;
        }
        kendaraan.detailKode();
    }

    public void countVehicle() {
        System.out.println("Total kendaraan: " + daftarKendaraan.size());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Rental sistem = new Rental();

        int N = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < N; i++) {
            if (!scanner.hasNextLine()) break;
            String[] bagian = scanner.nextLine().trim().split(" ");
            String perintah = bagian[0];

            switch (perintah) {
                case "ADD":
                    if (bagian.length >= 5)
                        sistem.addVehicle(bagian[1], bagian[2], bagian[3], Integer.parseInt(bagian[4]));
                    break;
                case "RENT":
                    if (bagian.length >= 3) {
                        boolean promo = bagian.length > 3 && bagian[3].equals("PROMO");
                        sistem.rentVehicle(bagian[1], Integer.parseInt(bagian[2]), promo);
                    }
                    break;
                case "RETURN":
                    if (bagian.length >= 2) sistem.returnVehicle(bagian[1]);
                    break;
                case "DETAIL":
                    if (bagian.length >= 2) sistem.detailVehicle(bagian[1]);
                    break;
                case "COUNT":
                    sistem.countVehicle();
                    break;
            }
        }
        scanner.close();
    }
}