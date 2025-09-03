public class Nilai {
    private String nim;
    private String nama;
    private double nilaiAbsen;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;
    private double nilaiAkhir;

    public void setNilai(String nim, String nama, double absen, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiAbsen = absen;
        this.nilaiTugas = tugas;
        this.nilaiUTS = uts;
        this.nilaiUAS = uas;
        this.nilaiAkhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);
    }

    public void cetakNilai() {
        System.out.println("NIM                 : " + nim);
        System.out.println("Nama                : " + nama);
        System.out.println("Nilai Absen [10%]   : " + nilaiAbsen);
        System.out.println("Nilai Tugas [20%]   : " + nilaiTugas);
        System.out.println("Nilai UTS   [30%]   : " + nilaiUTS);
        System.out.println("Nilai UAS   [40%]   : " + nilaiUAS);
        System.out.println("Nilai Akhir         : " + nilaiAkhir);
    }

    // main method langsung di class yang sama
    public static void main(String[] args) {
        Nilai n = new Nilai();

        // contoh data
        n.setNilai("22123456", "Budi", 80, 85, 75, 90);

        // cetak hasil
        n.cetakNilai();
    }
}
