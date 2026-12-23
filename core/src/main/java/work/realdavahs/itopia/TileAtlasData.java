package work.realdavahs.itopia;

public class TileAtlasData {

    public final int id;
    public final boolean isVisible;
    public final int x;
    public final int y;
    public final boolean isMarchingSquare;

    private TileAtlasData(int id, boolean isVisible, int x, int y, boolean isMarchingSquare) {
        this.id = id;
        this.isVisible = isVisible;
        this.x = x;
        this.y = y;
        this.isMarchingSquare = isMarchingSquare;
    }

    public static TileAtlasData createInvisible(int id) {
        // x, y, and marchingSquare are don't care when invisible
        return new TileAtlasData(id, false, 0, 0, false);
    }

    public static TileAtlasData createVisible(int id, int x, int y, boolean isMarchingSquare) {
        return new TileAtlasData(id, true, x, y, isMarchingSquare);
    }
}
