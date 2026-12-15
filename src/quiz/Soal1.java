package quiz;

import java.util.InputMismatchException;
import java.util.Scanner;

class Hewan {
    public void suara() {
        System.out.println("Suara hewan");
    }
}

class Kucing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Suara hewan : Meong meong");
    }
}

class Anjing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Suara hewan : Guk guk");
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan : ");

        try {
            int pilihan = input.nextInt();
            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih : Kucing");
                hewan.suara();
            } else if (pilihan == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih : Anjing");
                hewan.suara();
            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");
        }
        input.close();
    }
}