package quiz;

import java.util.InputMismatchException;
import java.util.Scanner;

class Kendaraan {
    protected String jenisKendaraan;
    protected int tarif;
    
    public int hitungBiaya (int jam){
        return tarif * jam;
    }
}

class Motor extends Kendaraan{
    public Motor(){
        jenisKendaraan = "Motor";
        tarif = 2000;
    }
    @Override
    public int hitungBiaya (int jam) {
        return tarif * jam;
    }
}

class Mobil extends Kendaraan{
    public Mobil(){
        jenisKendaraan = "Mobil";
        tarif = 5000;
    }
    @Override
    public int hitungBiaya (int jam){
        return tarif * jam;
    }
}

class Bus extends Kendaraan{
    public Bus(){
        jenisKendaraan = "Bus";
        tarif = 10000;
    }
    @Override
    public int hitungBiaya(int jam){
        return tarif * jam;
    }
}

public class Soal2 {
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        boolean berhasil = false;
        
        System.out.println("1. Motor");
        System.out.println("2. Mobil");
        System.out.println("3. Bus");
        
        while (!berhasil){
            try {
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();
                Kendaraan kendaraan;
                
                if (pilihan == 1){
                    kendaraan = new Motor();
                } else if (pilihan == 2){
                    kendaraan = new Mobil();
                } else if (pilihan == 3){
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan tidak tersedia.");
                }
                
                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();
                
                if (jam <= 0){
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }
                
                System.out.println("\n=== STRUK PARKIR ===");
                System.out.println("Jenis kendaraan : " + kendaraan.jenisKendaraan);
                System.out.println("Tarif per jam : Rp" + kendaraan.tarif);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + kendaraan.hitungBiaya(jam));
                berhasil = true;
                
            } catch (InputMismatchException e){
                System.out.println("Input harus berupa angka.");
                input.nextLine();
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
                if(!berhasil){
                    System.out.println("Silahkan masukan kembali data.");
                }
            }
        }
        
        input.close();
    }
}
