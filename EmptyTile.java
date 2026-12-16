import java.awt.Color;

public class EmptyTile extends Tile{
    public EmptyTile (){
        super(0);
    }
    @Override 
    public boolean canMergeWith(Tile other){
        return false;
    }
    @Override 
    public Color getColor(){
        return Color.BLACK;
    }
}
