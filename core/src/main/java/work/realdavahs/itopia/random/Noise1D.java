package work.realdavahs.itopia.random;

public abstract class Noise1D {

    public final long seed;

    protected Noise1D(long seed) {
        this.seed = seed;
    }

    public abstract float getNoise(float x);
}
