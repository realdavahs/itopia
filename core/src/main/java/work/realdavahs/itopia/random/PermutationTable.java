package work.realdavahs.itopia.random;

import java.util.Random;

public class PermutationTable {
    private final int[] p = new int[256];

    public PermutationTable(long seed) {
        for (int i = 0; i < 256; i++) {
            p[i] = i;
        }

        // Fisher-Yates shuffle
        Random random = new Random(seed);
        for (int i = 255; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = p[i];
            p[i] = p[j];
            p[j] = temp;
        }
    }

    /** Returns the gradient in [-1, 1] for lattice point x. */
    public float gradient(int x) {
        int h = p[x & 255];       // 0..255
        return h / 127.5f - 1f;   // -1..1
    }
}
