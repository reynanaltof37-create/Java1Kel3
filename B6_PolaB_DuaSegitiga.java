import javax.swing.*;

public class B6_PolaB_DuaSegitiga {
    public static void main(String[] args) {
        String angka = JOptionPane.showInputDialog("Masukkan Angka : ");
        int n = Integer.parseInt(angka);
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.print(" "); // spasi pemisah dua kolom
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
