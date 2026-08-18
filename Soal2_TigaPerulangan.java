public class Soal2_TigaPerulangan {
    public static void main(String[] args) {
        // FOR
        System.out.println("--- FOR ---");
        int totalFor = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
            totalFor += i;
        }
        System.out.println("\nTotal (for): " + totalFor);

        // WHILE
        System.out.println("--- WHILE ---");
        int i = 1, totalWhile = 0;
        while (i <= 10) {
            System.out.print(i + " ");
            totalWhile += i;
            i++;
        }
        System.out.println("\nTotal (while): " + totalWhile);

        // DO-WHILE
        System.out.println("--- DO-WHILE ---");
        int j = 1, totalDoWhile = 0;
        do {
            System.out.print(j + " ");
            totalDoWhile += j;
            j++;
        } while (j <= 10);
        System.out.println("\nTotal (do-while): " + totalDoWhile);
    }
}
