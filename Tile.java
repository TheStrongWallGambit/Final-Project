import java.awt.Color;
public abstract class Tile{
    private int value;

    public Tile (int a){
        value = a;
    }

    public int getValue(){
        return value;
    }

    public abstract boolean canMergeWith(Tile other);
    public abstract Color getColor();
}