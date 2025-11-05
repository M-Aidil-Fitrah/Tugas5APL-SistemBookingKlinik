public class KunjunganRumah implements JenisKonsultasi {

    @Override
    public void mulai(String namaPasien, String namaDokter) {
        System.out.println("--- Booking Dikonfirmasi: KUNJUNGAN RUMAH ---");
        System.out.println("Pasien: " + namaPasien);
        System.out.println("Dokter: " + namaDokter);
        System.out.println("Status: Dokter akan segera berangkat ke alamat pasien.");
    }
}