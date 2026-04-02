import java.util.Scanner;

public class latihanIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama anda: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan jurusan anda: ");
        String jurusan = scanner.nextLine();
        System.out.print("Masukkan IPS anda: ");
        double ips = scanner.nextDouble();

        int sks = 0;
        if (ips >= 3.5) {
            sks = 24;
            System.out.println("Selamat " + nama + ", anda berhak mengambil 24 SKS.");
        } else if (ips >= 3.0 && ips < 3.49) {
            sks = 22;
            System.out.println("Selamat " + nama + ", anda berhak mengambil 22 SKS.");
        } else if (ips >= 2.5 && ips < 2.99) {
            sks = 20;
            System.out.println("Selamat " + nama + ", anda berhak mengambil 20 SKS.");
        } else if (ips < 2.0 ) {
            sks = 18;
            System.out.println("Selamat " + nama + ", anda berhak mengambil 18 SKS.");
        }

        switch (sks) {  
            case 24:
                System.out.println("Baik Sekali");
                break;
            case 22:
                System.out.println("Baik");
                break;
            case 20:
                System.out.println("Cukup");
                break;
            case 18:
                System.out.println("Kurang");
                break;
            default:
                break;
        }

        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("Status: " + ips);
        System.out.println("SKS: " + sks);
        System.out.println("Terima kasih telah menggunakan program ini.");


        scanner.close();    
    }
}