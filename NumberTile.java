import java.awt.Color;

public class NumberTile extends Tile{
    public NumberTile(int a){
        super(a);
    }
    @Override 
    public boolean canMergeWith(Tile other){
        return other instanceof NumberTile && other.getValue() == getValue();
    }
    @Override 
    public Color getColor(){
        int shade = 30;
        for (int n = 2; n < getValue(); n = n*2){
            shade = shade+22;
        }
        shade = Math.min(shade, 255);
        return new Color(shade, shade, shade);
    }
}
