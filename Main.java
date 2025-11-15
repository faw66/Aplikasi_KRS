import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan NIM   : ");
        String nim = sc.nextLine();

        System.out.print("Masukkan Nama  : ");
        String nama = sc.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);
        KRS krs = new KRS(mhs);

        System.out.println("\nMasukkan mata kuliah (maksimal 24 SKS).");
        while (true) {
            System.out.print("\nKode MK     : ");
            String kode = sc.nextLine();
            System.out.print("Nama MK     : ");
            String namaMK = sc.nextLine();
            System.out.print("SKS MK      : ");
            int sks = sc.nextInt();
            sc.nextLine();

            MataKuliah mk = new MataKuliah(kode, namaMK, sks);

            if (!krs.tambahMK(mk)) {
                System.out.println("SKS melebihi batas 24. MK ini tidak ditambahkan.");
                break;
            }

            System.out.print("Tambah MK lagi? (y/n): ");
            String lagi = sc.nextLine();
            if (lagi.equalsIgnoreCase("n")) {
                break;
            }
        }

        krs.cetakKRS();

        sc.close();
    }
}
