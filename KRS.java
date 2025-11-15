import java.util.ArrayList;

public class KRS {
    private Mahasiswa mahasiswa;
    private ArrayList<MataKuliah> listMK = new ArrayList<>();
    private int totalSKS = 0;

    public KRS(Mahasiswa mhs) {
        this.mahasiswa = mhs;
    }

    public boolean tambahMK(MataKuliah mk) {
        if (totalSKS + mk.getSks() > 24) {
            return false;
        }
        listMK.add(mk);
        totalSKS += mk.getSks();
        return true;
    }

    public void cetakKRS() {
        System.out.println("\n===== KARTU RENCANA STUDI =====");
        System.out.println("NIM  : " + mahasiswa.getNim());
        System.out.println("Nama : " + mahasiswa.getNama());
        System.out.println("----------------------------------------");
        System.out.println("No | Kode    | Mata Kuliah            | SKS");
        System.out.println("----------------------------------------");

        int no = 1;
        for (MataKuliah mk : listMK) {
            System.out.printf("%-3d| %-8s| %-24s| %d\n",
                    no++, mk.getKode(), mk.getNama(), mk.getSks());
        }

        System.out.println("----------------------------------------");
        System.out.println("Total SKS: " + totalSKS);
        System.out.println();
        System.out.printf("%55s\n","Mengetahui KPS");
        System.out.println(" ");
        System.out.println(" ");
        System.out.printf("%55s\n",mahasiswa.getNama());
        System.out.printf("%55s\n","---------------------");
        System.out.printf("%55s\n",mahasiswa.getNim());
    }
}
