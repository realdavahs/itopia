package work.realdavahs.itopia.random;

public class PerlinNoise1D extends Noise1D {

    private final PermutationTable table;

    public PerlinNoise1D(long seed) {
        super(seed);
        table = new PermutationTable(seed);
    }

    public float getNoise(float x) {

        // get the two nearest lattice points (two nearest integers)
        int l1 = (int)x;
        int l2 = l1 + 1;

        // get the gradient of both lattice points from the permutation table
        float m1 = table.gradient(l1);
        float m2 = table.gradient(l2);

        // calculate the dot product of the gradient with the respective offset vector
        float d1 = m1 * (x - l1);
        float d2 = m2 * (x - l2);

        // interpolate the dot product with fade function
        return d1 + fade(x - l1) * (d2 - d1);
    }

    private float fade(float x) {
        return x * x * x * (x * (x * 6f - 15f) + 10f);
    }

}
