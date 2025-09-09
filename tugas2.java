import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
    
    String namaBapak;
    String namaKelurahan;
    int awalKwH;
    int akhirKwH;
    int biayaBeban;
    int totalPemakaian;
    int totalTarif;
    int totalPajak;
    int totalBiaya;
    Scanner dayaListrik = new Scanner(System.in);

    System.out.print("Masukkan Nama");
    namaBapak = dayaListrik.nextLine();
    System.out.print("Kelurahan");
    namaKelurahan = dayaListrik.nextLine();
    System.out.print("Masukkan posisi awal KwH Meter");
    awalKwH = dayaListrik.nextInt();
    System.out.print("Masukkan posisi akhir KwH Meter");
    akhirKwH = dayaListrik.nextInt();
    System.out.print("Masukkan biaya beban saat ini");
    biayaBeban = dayaListrik.nextInt();
    System.out.print("Masukkan PPJ dalam persen");
    float Masukkan_PPJ_dalam_persen = dayaListrik.nextFloat();

    totalPemakaian = akhirKwH - awalKwH;
    totalTarif = biayaBeban * totalPemakaian;
    totalPajak = totalTarif * 10/100;
    totalBiaya = totalPajak + totalTarif;

    System.out.println("\n===================PLN Java===================");
    System.out.printf("%-10s:%s\n", "Nama", namaBapak);
    System.out.printf("%-10s:%s\n", "Kelurahan", namaKelurahan);
    System.out.printf("%-26s:%d Kwh Meter\n", "Pemakaian bulan ini", totalPemakaian);
    System.out.printf("%-14s:Rp %d,-\n", "Tarif Listrik", totalTarif);
    System.out.printf("%-14s:Rp %d,-\n", "PPJ 10%", totalPajak);
    System.out.printf("%-14s:Rp %d,-\n", "Total Bayar", totalBiaya);
    System.out.println("==============================================");

    }
}
