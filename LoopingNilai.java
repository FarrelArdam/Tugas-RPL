import java.util.Scanner;

public class LoopingNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // System.out.println("Masukkan nilai: ");
        // int nilai = input.nextInt();        
        int temp = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Masukkan nilai ke-" + i + ": ");
            int nilaiKe = input.nextInt();
            temp += nilaiKe;
        }
        System.out.println("Total nilai yang dimasukkan: " + temp); 
        input.close();
    }
}
