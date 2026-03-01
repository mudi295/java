class Mahasiswa {
    // Atribut / Property 
    private String nama;
    private int umur;

    // Constructor
    Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    // Getter
    public String getNama() {
        return this.nama;
    }

    public int getUmur() {   // <-- diperbaiki
        return this.umur;
    }

    // Setter 
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        }
    }

    // Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("Nama : " + this.nama);
        System.out.println("Umur : " + this.umur + " Tahun");
    }
}

// Class utama
public class DemoMahasiswa {

    public static void main(String[] args) {

       Mahasiswa mhs1 = new Mahasiswa("Budi", 20);
       Mahasiswa mhs2 = new Mahasiswa("Siti", 19);

       System.out.println("Data awal");
       System.out.println("Mahasiswa 1: " + mhs1.getNama() + ", " + mhs1.getUmur());
       System.out.println("Mahasiswa 2: " + mhs2.getNama() + ", " + mhs2.getUmur());

       mhs1.setNama("Budi Santoso");
       mhs1.setUmur(21);

       mhs2.setNama("Siti Fatimah");
       mhs2.setUmur(20);

       System.out.println("\nSetelah diubah (Menggunakan Setter)");
       mhs1.tampilkanInfo();
       mhs2.tampilkanInfo();
    }
}

