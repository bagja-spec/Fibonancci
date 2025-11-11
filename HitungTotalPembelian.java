import java.util.Scanner;

public class HitungTotalPembelian {
    
    public static double hitungTotalHarga(double hargaSatuan, int jumlahBarang, double diskon) {
        double totalHarga = hargaSatuan * jumlahBarang;

        if (totalHarga > 500000) {
            double potongan = totalHarga * (diskon / 100);
            System.out.println("Potongan harga sebesar: " + potongan);
            totalHarga -= potongan;
        } else {
            System.out.println("Total pembelian tidak melebihi 500.000, tidak ada diskon.");
        }

        return totalHarga;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga satuan barang: ");
        double hargaSatuan = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlahBarang = input.nextInt();

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        double totalSetelahDiskon = hitungTotalHarga(hargaSatuan, jumlahBarang, diskon);

        System.out.println("Total harga setelah diskon: " + totalSetelahDiskon);
        
        input.close();
    }
}
