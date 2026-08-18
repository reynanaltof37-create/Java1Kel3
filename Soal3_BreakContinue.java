public class Soal3_BreakContinue {
    public static void main(String[] args) {
        // Jika angka == 3 -> continue (lompati)
        // Jika angka == 7 -> break (hentikan)
        for (int angka = 1; angka <= 10; angka++) {
            if (angka == 3) {
                continue; // lompati angka 3, tidak dicetak
            }
            if (angka == 7) {
                break; // hentikan perulangan saat angka = 7
            }
            System.out.println(angka);
        }
        // Output yang dihasilkan: 1 2 4 5 6
        // (3 dilewati oleh continue, loop berhenti total saat angka=7)
    }
}
