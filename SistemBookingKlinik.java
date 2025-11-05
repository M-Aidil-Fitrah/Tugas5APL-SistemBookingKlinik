import java.util.Scanner;

public class SistemBookingKlinik {
    
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        System.out.println("=== Sistem Booking Klinik ===");
        System.out.print("Masukkan Nama Pasien: ");
        String pasien = scanner.nextLine();
        System.out.print("Masukkan Nama Dokter Pilihan (cth: Dr. Budi): ");
        String dokter = scanner.nextLine();
        
        System.out.println("\nMasukkan jenis konsultasi: 'TatapMuka', 'Telemedicine', atau 'KunjunganRumah'");
        String jenisBooking = scanner.next();
        System.out.println("Jenis yang dipilih: " + jenisBooking);

        // 1. Membuat Context
        BookingKlinik booking = new BookingKlinik();

        // 2. Client memilih strategi yang sesuai saat runtime
        if ("TatapMuka".equalsIgnoreCase(jenisBooking)) {
            booking.setJenisKonsultasi(new KonsultasiTatapMuka());
        } else if ("Telemedicine".equalsIgnoreCase(jenisBooking)) {
            booking.setJenisKonsultasi(new KonsultasiTelemedicine());
        } else if ("KunjunganRumah".equalsIgnoreCase(jenisBooking)) {
            booking.setJenisKonsultasi(new KunjunganRumah());
        } else {
            System.out.println("Jenis konsultasi tidak valid.");
            scanner.close();
            return; // Keluar dari program
        }
        
        System.out.println("\nStrategi Booking yang digunakan: " + booking.getJenisKonsultasi().getClass().getSimpleName());
        
        // 3. Menjalankan metode pada context
        booking.prosesBooking(pasien, dokter);
        
        scanner.close();
    }
}