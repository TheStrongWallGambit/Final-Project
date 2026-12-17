import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
// draws the game and reads the arrow keys 
public class GamePanel extends JPanel implements KeyListener{
    private Board board;
    // makes a new board and starts listening for keys 
    public GamePanel() {
        board = new Board();
        setPreferredSize(new Dimension(400, 450));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }

    @Override 
    // draws the score, the tiles and Game Over 
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + board.getScore(), 10, 35);
        if (board.isGameOver()) {
            g.drawString("Game Over", 225, 35);
        }
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                drawTile(g,board.getTile(r, c), c* 100, r * 100 + 50);
           }
        }     
    }
    // draws one tile with its top left corner at x, y
    public void drawTile(Graphics g, Tile t, int x, int y) {
        g.setColor(t.getColor());
        g.fillRect(x+5, y+5, 90, 90);
        if (t.getValue() != 0) {
            if (t.getValue() < 64) {
                g.setColor(Color.WHITE);
            }
            else{
                g.setColor(Color.BLACK);
            }
            String text = "" + t.getValue();
            int width = g.getFontMetrics().stringWidth(text);
            g.drawString(text, x + 50 - width / 2, y + 60);
        }
    }
    // moves the board when you press an arrow key
    @Override 
    public void keyPressed(KeyEvent e){
        int turns = -1;
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            turns = 0;
        }
        else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            turns = 1;
        }
        else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            turns = 2;
        }
        else if (e.getKeyCode() == KeyEvent.VK_UP) {
            turns = 3;
        }
        // turn it so the direction you pressed faces left
        if (turns != -1){
            // turn it the rest of the way back
            for (int i = 0; i < turns; i++) {
                board.rotate();
            }
            boolean moved = board.moveLeft();
            for (int i = turns; i < 4; i++) {
                board.rotate();
            }
            if (moved) {
                board.addRandomTile();
            }
            // not used but KeyListener needs it
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override 
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args){
        JFrame frame = new JFrame("2048");
        frame.add(new GamePanel());
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
