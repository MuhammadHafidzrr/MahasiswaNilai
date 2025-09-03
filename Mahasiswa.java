public class Mahasiswa {
    public void membaca() {
        System.out.println("Mahasiswa sedang membaca buku.");
    }

    public void nyontek() {
        System.out.println("Mahasiswa sedang menyontek saat ujian.");
    }

    public void modifikasi() {
        System.out.println("Mahasiswa sedang memodifikasi tugas.");
    }

    // main method ada di class yang sama
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        mhs.membaca();
        mhs.nyontek();
        mhs.modifikasi();
    }
}
