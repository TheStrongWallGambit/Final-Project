import java.awt.Color;
// a blank square, used so the grid never has null in it 
public class EmptyTile extends Tile{
    // value is always 0 
    public EmptyTile (){
        super(0);
    }
    @Override 
    // never merges with anything 
    public boolean canMergeWith(Tile other){
        return false;
    }
    @Override 
    // black so it blends into the background 
    public Color getColor(){
        return Color.BLACK;
    }
}
