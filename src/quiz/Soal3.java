package quiz;

import java.util.InputMismatchException;
import java.util.Scanner;

class Pengiriman {
    protected String namaLayanan;
    protected int berat;
    protected int tarif;
    protected int biayaTambahan;

    public Pengiriman(String namaLayanan, int tarif, int biayaTambahan) {
        this.namaLayanan = namaLayanan;
        this.tarif = tarif;
        this.biayaTambahan = biayaTambahan;
    }

    public void cekBerat(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang tidak boleh kurang dari 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        this.berat = berat;
    }

    public int hitungBiaya(int berat) throws Exception {
        cekBerat(berat);
        return berat * tarif;
    }
}

class Reguler extends Pengiriman {
    public Reguler() {
        super("Reguler", 10000, 0);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        cekBerat(berat);
        return berat * tarif;
    }
}

class Express extends Pengiriman {
    public Express() {
        super("Express", 20000, 5000);
    }

    protected Express(String namaLayanan, int biayaTambahan) {
        super(namaLayanan, 20000, biayaTambahan);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        cekBerat(berat);
        return (berat * tarif) + 5000;
    }
}

class ExpressPremium extends Express {
    public ExpressPremium() {
        super("Express Premium", 15000);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + 10000;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pengiriman[] daftar = {new Reguler(), new Express(), new ExpressPremium()};

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;
        boolean jalan = true;

        while (jalan) {
            System.out.println();
            System.out.println("1. Reguler  2. Express");
            System.out.println("3. Express Premium  0. Keluar");
            System.out.print("Pilih layanan : ");

            String bagian = "Pilihan layanan";

            try {
                int pilihan = input.nextInt();
                input.nextLine();

                if (pilihan == 0) {
                    jalan = false;
                } else {
                    Pengiriman layanan = daftar[pilihan - 1];

                    System.out.print("Nama pelanggan : ");
                    String nama = input.nextLine();

                    bagian = "Berat barang";
                    System.out.print("Berat barang : ");
                    int berat = input.nextInt();
                    input.nextLine();

                    int total = layanan.hitungBiaya(berat);

                    System.out.println("=== STRUK PENGIRIMAN ===");
                    System.out.println("Nama pelanggan : " + nama);
                    System.out.println("Jenis layanan : " + layanan.namaLayanan);
                    System.out.println("Berat barang : " + layanan.berat + " kg");
                    System.out.println("Tarif per kg : Rp" + layanan.tarif);
                    System.out.println("Biaya tambahan : Rp" + layanan.biayaTambahan);
                    System.out.println("Total biaya : Rp" + total);
                    System.out.println("Transaksi berhasil.");

                    jumlahTransaksi++;
                    totalPendapatan += total;
                }

            } catch (InputMismatchException e) {
                input.nextLine(); // buang input yang salah
                System.out.println(bagian + " harus berupa bilangan bulat.");
                System.out.println("Transaksi gagal.");

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");

            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");

            } finally {
                if (jalan) {
                    System.out.println("Proses transaksi selesai.");
                }
            }
        }

        System.out.println("Jumlah transaksi berhasil : " + jumlahTransaksi);
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
        System.out.println("Terima kasih. Program selesai.");
        input.close();
    }
}