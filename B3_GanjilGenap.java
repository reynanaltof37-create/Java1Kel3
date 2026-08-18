import javax.swing.*;
import java.util.Scanner;

public class B3_GanjilGenap {
    public static void main(String[] args) {
        // A. NIM Genap - input lewat Konsol (Scanner)
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah data (n) untuk NIM Genap: ");
        int n1 = sc.nextInt();

        int jumlahGenap = 0, totalGenap = 0;
        System.out.println("Bilangan Genap:");
        for (int i = 1; i <= n1; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
                jumlahGenap++;
                totalGenap += i;
            }
        }
        System.out.println("\nBanyak bilangan genap: " + jumlahGenap);
        System.out.println("Jumlah total bilangan genap: " + totalGenap);

        // B. NIM Ganjil - input lewat JOptionPane
        String inputStr = JOptionPane.showInputDialog("Masukkan jumlah data (n) untuk NIM Ganjil:");
        int n2 = Integer.parseInt(inputStr);

        int jumlahGanjil = 0, totalGanjil = 0;
        StringBuilder hasilGanjil = new StringBuilder("Bilangan Ganjil:\n");
        for (int i = 1; i <= n2; i++) {
            if (i % 2 != 0) {
                hasilGanjil.append(i).append(" ");
                jumlahGanjil++;
                totalGanjil += i;
            }
        }
        hasilGanjil.append("\nBanyak bilangan ganjil: ").append(jumlahGanjil);
        hasilGanjil.append("\nJumlah total bilangan ganjil: ").append(totalGanjil);

        JOptionPane.showMessageDialog(null, hasilGanjil.toString());
    }
}
