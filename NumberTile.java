import java.awt.Color;


public class NumberTile extends Tile{
    public NumberTile(int a){
        super(a);
    }
    @Override 
    // only merges with another number tile that has the same value 
    public boolean canMergeWith(Tile other){
        return other instanceof NumberTile && other.getValue() == getValue();
    }
    // bigger number = lighter gray, 2 is almost black and 2048 is almost white 
    @Override 
    public Color getColor(){
        int shade = 30;
        for (int n = 2; n < getValue(); n = n*2){
            shade = shade+22;
        }
        // 255 is the highest a color can go
        shade = Math.min(shade, 255);
        return new Color(shade, shade, shade);
    }
}
