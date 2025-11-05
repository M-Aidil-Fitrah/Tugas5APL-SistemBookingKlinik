public class KonsultasiTelemedicine implements JenisKonsultasi {

    @Override
    public void mulai(String namaPasien, String namaDokter) {
        System.out.println("--- Booking Dikonfirmasi: TELEMEDICINE ---");
        System.out.println("Pasien: " + namaPasien);
        System.out.println("Dokter: " + namaDokter);
        System.out.println("Status: Link video call akan dikirim ke email/WhatsApp pasien.");
    }
}