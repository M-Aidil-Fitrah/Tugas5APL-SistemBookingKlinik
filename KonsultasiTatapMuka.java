public class KonsultasiTatapMuka implements JenisKonsultasi {

    @Override
    public void mulai(String namaPasien, String namaDokter) {
        System.out.println("--- Booking Dikonfirmasi: TATAP MUKA ---");
        System.out.println("Pasien: " + namaPasien);
        System.out.println("Dokter: " + namaDokter);
        System.out.println("Status: Silakan datang ke klinik 15 menit sebelum jadwal.");
    }
}