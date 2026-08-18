public class B2_PerhitunganAngka {
    public static void main(String[] args) {
        // A. 4^3 + 5^2  (pangkat dihitung pakai perulangan)
        int hasilA1 = 1;
        for (int i = 1; i <= 3; i++) hasilA1 *= 4;   // 4^3
        int hasilA2 = 1;
        for (int i = 1; i <= 2; i++) hasilA2 *= 5;   // 5^2
        int a = hasilA1 + hasilA2;
        System.out.println("A. 4^3 + 5^2 = " + a);

        // B. 5! + 4!  (faktorial pakai perulangan)
        int fak5 = 1;
        for (int i = 1; i <= 5; i++) fak5 *= i;
        int fak4 = 1;
        for (int i = 1; i <= 4; i++) fak4 *= i;
        int b = fak5 + fak4;
        System.out.println("B. 5! + 4! = " + b);

        // C. (4^2 + 5^1) / 5 + 4^2
        int p1 = 1;
        for (int i = 1; i <= 2; i++) p1 *= 4;  // 4^2
        int p2 = 1;
        for (int i = 1; i <= 1; i++) p2 *= 5;  // 5^1
        int p3 = 1;
        for (int i = 1; i <= 2; i++) p3 *= 4;  // 4^2 lagi
        double c = (double) (p1 + p2) / 5 + p3;
        System.out.println("C. (4^2 + 5^1)/5 + 4^2 = " + c);
    }
}
