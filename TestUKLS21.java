import java.util.Scanner;

public class TestUKLS21 {
    //Fungsi untuk menghitung volume tabung
    static double hitungTestUKLS21(double jariJari, double tinggi) {
        double volume = Math.PI * jariJari * jariJari * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        //input dari pengguna
        System.out.println("Masukkan jari-jari tabung (cm): ");
        double r = input.nextDouble();

        System.out.println("Masukkan tinggi tabung (cm): ");
        double t = input.nextDouble();

        double volume = hitungTestUKLS21(r, t);
        System.out.println("Volume tabung adalah: " + volume + " cm³");
    }
}
