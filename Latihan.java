import java.util.Scanner;
public class Latihan {
     public static double luaspersegi(double sisi) {
        return sisi * sisi;
    }

    public static double luaspersegipanjang(double panjang, double lebar) {
        return panjang * lebar;
    }

    public static double luassegitiga(double alas, double tinggi, boolean segitiga) {
        return 0.5 * alas * tinggi;
    }

    public static double lingkaran(float r) {
        return Math.PI * r * r;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("1. Menghitung Luas Persegi");
            System.out.println("2. Menghitung Luas Persegi Panjang");
            System.out.println("3. Menghitung Luas Segitiga");
            System.out.println("4. Menghitung Lingkaran");
            System.out.println("5. Keluar");
            System.out.print("Masukkan Pilihan : ");
            pilihan = in.nextInt();

            switch (pilihan) {
                case 1 :
                    System.out.print("Masukkan Sisi : ");
                    double sisi = in.nextDouble();
                    System.out.println("Luas Persegi = "+luaspersegi(sisi));
                    break;

                case 2 : 
                    System.out.print("Masukkan Panjang : ");
                    double panjang = in.nextDouble();
                    System.out.print("Masukkan Lebar : ");
                    double lebar = in.nextDouble();
                    System.out.println("Luas Persegi Panjang = "+luaspersegipanjang(panjang, lebar));
                    break;

                case 3 :
                    System.out.print("Masukkan Alas : ");
                    double a = in.nextDouble();
                    System.out.print("Masukkan TInggi : ");
                    double t = in.nextDouble();
                    System.out.print("Luas Segitiga = "+luassegitiga(a, t, false));
                    break;
                
                case 4 : 
                    System.out.println("Masukkan Jari-jari Lingkaran : ");
                    int r = in.nextInt();
                    System.out.println("Luas Lingkaran = "+lingkaran(r));
                    break;
                
                case 5 :
                    System.out.println("Terima kasih! Program selesai.");
                        break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
        } while (pilihan != 5);
    }
}
