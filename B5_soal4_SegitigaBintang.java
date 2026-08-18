import javax.swing.*;

public class B5_soal4_SegitigaBintang {
    public static void main(String[] args) {
        String angka = JOptionPane.showInputDialog("Masukkan Angka Yang Anda Inginkan : ");
        int n = Integer.parseInt(angka);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
