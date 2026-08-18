public class B8_Grade5_BreakContinueLabel {
    public static void main(String[] args) {
        String names[] = {"Joko", "Bhekti", "Hendi", "Prasekti"};

        for (int i = 0; i < names.length; i++) {
            if (!names[i].equals("Bhekti")) {
                System.out.println(names[i]);
                continue; // Akan dilanjutkan
            }
        }

        // Perulangan Pertama: BERHENTI (break) saat ketemu "Bhekti"
        System.out.println("--- Perulangan Pertama (break) ---");
        cariBerhenti:
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals("Bhekti")) {
                System.out.println("Ditemukan di index " + i + ", berhenti.");
                break cariBerhenti;
            }
            System.out.println("Cek: " + names[i]);
        }

        // Perulangan Kedua: LANJUT (continue) saat ketemu "Bhekti"
        System.out.println("--- Perulangan Kedua (continue) ---");
        cariLanjut:
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals("Bhekti")) {
                System.out.println("Ditemukan di index " + i + ", lanjut ke elemen berikutnya.");
                continue cariLanjut;
            }
            System.out.println("Cek: " + names[i]);
        }
    }
}
