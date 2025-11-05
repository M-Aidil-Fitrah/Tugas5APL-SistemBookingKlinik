public class BookingKlinik {
    
    // Context mengutamakan komposisi, memiliki referensi ke Strategy Interface
    private JenisKonsultasi jenisKonsultasi;

    // Setter untuk mengganti strategi secara dinamis
    public void setJenisKonsultasi(JenisKonsultasi jenisKonsultasi) {
        this.jenisKonsultasi = jenisKonsultasi;
    }

    public JenisKonsultasi getJenisKonsultasi() {
        return jenisKonsultasi;
    }

    // Context mendelegasikan pekerjaan ke objek strategi
    public void prosesBooking(String namaPasien, String namaDokter) {
        if (jenisKonsultasi == null) {
            System.out.println("Harap pilih jenis konsultasi terlebih dahulu.");
            return;
        }
        // Memanggil metode dari interface, bukan implementasi
        jenisKonsultasi.mulai(namaPasien, namaDokter);
    }
}