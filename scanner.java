import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Scanner Toko = new Scanner(System.in);

    System.out.println("Enter nama, jumlah, dan harga:");

    // String input
    String nama = Toko.nextLine();

    // Numerical input
    int jumlah = Toko.nextInt();
    double harga = Toko.nextDouble();
    double total = jumlah * (double) harga;

    // Output input by user
    System.out.println("Nama: " + nama);
    System.out.println("Jumlah: " + jumlah);
    System.out.println("Harga: " + harga);
    System.out.println("Total: " + total);
    
    Toko.close();
  }
}