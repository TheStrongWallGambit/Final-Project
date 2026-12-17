import java.util.ArrayList;
// keeps track of the grid and the score 
public class Board {
    private Tile[][] grid;
    private int score;
    // makes an empty board and adds 2 random tiles 
    public Board() {
        grid = new Tile[4][4];
        score = 0;
        for (int r = 0; r < 4; r++){
            for (int c = 0; c < 4; c++){
                grid[r][c] = new EmptyTile();
            }
        }
        addRandomTile();
        addRandomTile();
    }
    // tile at row r, column c 
    public Tile getTile(int r, int c){
        return grid[r][c];
    }

    public int getScore(){
        return score;
    }
    // puts a 2 or a 4 in a random empty spot 
    public void addRandomTile(){
        ArrayList<Integer> spots = new ArrayList<Integer>();
        for (int i = 0; i < 16; i++){
            if (grid[i / 4][i % 4].getValue() == 0){
                spots.add(i);
            }
            // 10% chance of a 4
        }
        if (spots.size() > 0){
            int spot = spots.get((int) (Math.random() * spots.size()));
            double chance = Math.random();
            int value = 2;
            if (chance < 0.1){
                value = 4;
            }
            grid[spot / 4][spot % 4] = new NumberTile(value);
            // combines matching tiles in a row, calls itself on the next spot
        }
        // base case: the last tile has nothing next to it
    }

    public void merge(ArrayList<Tile> list, int i){
        if (i >= list.size()-1) {
            return;
        }
        if (list.get(i).canMergeWith(list.get(i + 1))) {
            list.set(i, new NumberTile(list.get(i).getValue() * 2));
            list.remove(i + 1);
            score += list.get(i).getValue();
        }
        // slides every row left, returns true if anything moved
        merge(list, i + 1);
    }

    public boolean moveLeft(){
        boolean moved = false;
        for (int r = 0; r < 4; r++){
            ArrayList<Tile> list = new ArrayList<Tile>();
            for (int c = 0; c < 4; c++){
                if (grid[r][c].getValue() != 0) {
                    list.add(grid[r][c]);
                }
            }
            merge(list, 0);
            while (list.size() < 4) {
                list.add(new EmptyTile());
            }
            for (int c = 0; c < 4; c++){
                if(grid[r][c].getValue() != list.get(c).getValue()) {
                    moved = true;
                }
                // turns the board clockwise so moveLeft works for every direction
                grid[r][c] = list.get(c);
            }
        }
        return moved;
    }
    public  void rotate() {
        Tile[][] copy = new Tile [4][4];
        for (int r = 0; r < 4; r++) {
            // true if the board is full and nothing can merge
            for (int c = 0; c < 4; c++) {
                copy[c][3 - r] = grid[r][c];
            }
        }
        grid = copy;
    }

    public boolean isGameOver() {
        for (int r = 0; r<4; r++) {
            for (int c = 0; c<4; c++) {
                if (grid[r][c].getValue() == 0 || (c < 3 && grid[r][c].canMergeWith(grid[r][c+1])) || (r < 3 && grid[r][c].canMergeWith(grid[r+1][c]))){
                    return false;
                }
            }
        }
        return true;
    }
     public static void main(String[] args) {
        Board b = new Board();
        ArrayList<Tile> row = new ArrayList<Tile>();
        for (int i = 0; i<4; i++){
            row.add(new NumberTile(2));
        }
        b.merge(row, 0);
        for (Tile t: row){
            System.out.print(t.getValue() + " ");
        }
     }
}
