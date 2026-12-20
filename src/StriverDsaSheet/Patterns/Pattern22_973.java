package StriverDsaSheet.Patterns;

public class Pattern22_973 {
    public static void pattern22(int n) {
        int size = 2 * n - 1;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int min = Math.min(
                        Math.min(i, j),
                        Math.min(size - 1 - i, size - 1 - j)
                );

                System.out.print((n - min) + " ");
            }
            System.out.println();
        }
    }

    static void main() {
        pattern22(5);
    }
}
