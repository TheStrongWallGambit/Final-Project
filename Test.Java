import java.util.ArrayList;

public class Tests {
    public static void main(String[] args) {
        Board b = new Board();

        ArrayList<Tile> row = new ArrayList<Tile>();
        for (int i = 0; i < 4; i++) {
            row.add(new NumberTile(2));
        }
        b.merge(row, 0);
        System.out.print("Test 1: ");
        for (Tile t : row) {
            System.out.print(t.getValue() + " ");
        }
        System.out.println("score " + b.getScore());

        ArrayList<Tile> empty = new ArrayList<Tile>();
        b.merge(empty, 0);
        System.out.println("Test 2: size " + empty.size());

        ArrayList<Tile> one = new ArrayList<Tile>();
        one.add(new NumberTile(2));
        b.merge(one, 0);
        System.out.println("Test 3: " + one.get(0).getValue());

        System.out.println("Test 4: " + new NumberTile(2).canMergeWith(null));
    }
}