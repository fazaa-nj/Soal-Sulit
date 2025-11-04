import java.util.Scanner;
public class nilaiSiswa {
    public static void main(String[] args) {
     Scanner input = new Scanner (System.in);
     System.out.println("Masukkan Jumlah Siswa");
     int jumlahSiswa = input.nextInt();
     int temp = 0;

     for (int i = 1; i <= jumlahSiswa; i++) {
        System.out.println("Masukkan Jumlah Siswa ke-"+i);
        int nilaiSiswa = input.nextInt();
        temp += nilaiSiswa;
     }
        System.out.println("Nilai rata-rata siswa adalah "+(temp/jumlahSiswa));
    }
}
