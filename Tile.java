import java.awt.Color;

// parent class for every square on the board
public abstract class Tile{
    private int value;
    // saves the number for the tile 
    public Tile (int a){
        value = a;
    }
    // returns the number, needed since value is private 
    public int getValue(){
        return value;
    }
    // true if it can merge with the other tile, each subclass writes its own 
    public abstract boolean canMergeWith(Tile other);
    // color of the tile, each subclass writes its own 
    public abstract Color getColor();
}