import java.util.Scanner;
import java.util.ArrayList;

abstract class Student {
    private String nama;
    private int saldo;

    public Student (String nama) {
        this.nama = nama;
        this.saldo = 0;
    }

    public String getNama() {
        return this.nama;
    }
    public int getSaldo() {
        return this.saldo;
    }

    public void save(int jumlah) {
        this.saldo += jumlah;
    }
    public void ambilTabungan(int jumlah) {
        this.saldo -= jumlah;
    }
    public abstract void take(int jumlah);
}
    //REGULER
class Reguler extends Student {
    public Reguler(String nama) {
        super(nama);
    }
    @Override
    public void take(int jumlah) {
        ambilTabungan(jumlah);
    }
}
    //BEASISWA
class Beasiswa extends Student {
    public Beasiswa(String nama) {
        super(nama);
    }
    @Override
    public void take(int jumlah) {
        ambilTabungan(jumlah-1000);
    }
}

public class TabunganSiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        input.nextLine();

        ArrayList<Student> daftarSiswa = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = input.nextLine();
            String[] parts = line.split(" ");
            String perimtah = parts[0];

            if (perimtah.equals("CREATE")) {
                String tipe = parts[1];
                String nama = parts[2];

                Student cari = null;
                for (Student s : daftarSiswa) {
                    if (s.getNama().equals(nama)) {
                        cari = s;
                        break;
                    }
                }
                if (cari != null) {
                    System.out.println("Akun sudah terdaftar");
                } else {
                    Student a;
                    if (tipe.equals("REGULER")) {
                        a = new Reguler(nama);
                    } else {
                        a = new Beasiswa(nama);
                    }
                    daftarSiswa.add(a);
                    System.out.println(tipe + " " + nama + " berhasil dibuat");
                }
            }
            
            else if (perimtah.equals("SAVE")) {
                String nama = parts[1];
                int jumlah = Integer.parseInt(parts[2]);
                
                Student cari = null;
                for (Student s : daftarSiswa) {
                    if (s.getNama().equals(nama)) {
                        cari = s;
                        break;
                    }
                }
                
                if (cari == null) {
                    System.out.println("Akun tidak ditemukan");
                } else {
                    cari.save(jumlah);
                    System.out.println("Saldo " + nama + ": " + cari.getSaldo());
                }
            }
            
            else if (perimtah.equals("TAKE")) {
                String nama = parts[1];
                int jumlah = Integer.parseInt(parts[2]);
                
                Student cari = null;
                for (Student s : daftarSiswa) {
                    if (s.getNama().equals(nama)) {
                        cari = s;
                        break;
                    }
                }
                
                if (cari == null) {
                    System.out.println("Akun tidak ditemukan");
                } else if (cari.getSaldo() < jumlah) {
                    System.out.println("Saldo " + nama + " tidak cukup");
                } else {
                    cari.take(jumlah);
                    System.out.println("Saldo " + nama + ": " + cari.getSaldo());
                }
            }

            else if (perimtah.equals("CHECK")) {
                String nama = parts[1];

                Student cari = null;
                for (Student s : daftarSiswa) {
                    if (s.getNama().equals(nama)) {
                        cari = s;
                        break;
                    }
                }
                String tipe = " ";
                if (cari instanceof Reguler) {
                    tipe = "REGULER";
                } else {
                    tipe = "BEASISWA";
                }
                System.out.println(nama + " | " + tipe + " | saldo: " + cari.getSaldo());
            }
        }
    }
}