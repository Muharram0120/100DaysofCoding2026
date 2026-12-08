public class Day098 {

    public static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n tidak boleh negatif");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int jumlahSuku = 10;

        System.out.println("Deret Fibonacci (" + jumlahSuku + " suku pertama):");
        for (int i = 0; i < jumlahSuku; i++) {
            System.out.print(fibonacci(i) + (i < jumlahSuku - 1 ? ", " : ""));
        }
        System.out.println();

        int target = 7;
        System.out.println("Fibonacci ke-" + target + " = " + fibonacci(target));
    }
}
