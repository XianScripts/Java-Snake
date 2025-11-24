package snake;

/**
 * SNAKE
 */

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

// Enumerated type representing the snake's direction
enum Direction {
  RIGHT, LEFT, UP, DOWN;
}

public class Snake extends Canvas implements KeyListener {

  // Game objects
  private LinkedList<Rectangle> snake;
  private Rectangle pellet;
  private Rectangle obstacle;
  private Rectangle obstacle2;
  private Rectangle obstacle3;
  private Rectangle obstacle4;
  private Rectangle obstacle5;
  private Direction direction;
  

  // Constants
  private final int WIDTH = 400;
  private final int HEIGHT = 400;
  private final int SIZE = 10; // Side length of squares
  private final int[] SIZES = new int[] {10, 20, 30};
  public static int getRandom(int[] array) {
	  int rnd = new Random().nextInt(array.length);
	  return array[rnd];
//	  https://stackoverflow.com/questions/8065532/how-to-randomly-pick-an-element-from-an-array
  }
  Random rand = new Random();
  private int rand1 = getRandom(SIZES);
  private int rand2 = getRandom(SIZES);
  private int rand3 = getRandom(SIZES);
  private int rand4 = getRandom(SIZES);
  private int rand5 = getRandom(SIZES);
  private int rand6 = getRandom(SIZES);
  private int rand7 = getRandom(SIZES);
  private int rand8 = getRandom(SIZES);
  private int rand9 = getRandom(SIZES);
  private int rand10 = getRandom(SIZES);
  private int loc1x = rand.nextInt(350);
  private int loc1y = rand.nextInt(350);
  private int loc2x = rand.nextInt(350);
  private int loc2y = rand.nextInt(350);
  private int loc3x = rand.nextInt(350);
  private int loc3y = rand.nextInt(350);
  private int loc4x = rand.nextInt(350);
  private int loc4y = rand.nextInt(350);
  private int loc5x = rand.nextInt(350);
  private int loc5y = rand.nextInt(350);
  // It's not pretty, but it works

  /**
   * Constructor - set initial positions of snake and pellet
   */
  public Snake() {
    // Set up game window and listen for keyboard
    setSize(WIDTH, HEIGHT);
    addKeyListener(this);
    

    // Starting locations
    this.snake = new LinkedList<Rectangle>();
    this.snake.add(new Rectangle(90, 90, SIZE, SIZE));
    this.snake.add(new Rectangle(90 - SIZE, 90, SIZE, SIZE));
    this.pellet = new Rectangle(300, 240, SIZE, SIZE);
    this.obstacle = new Rectangle(loc1x, loc1y, rand1, rand2);
    this.obstacle2 = new Rectangle(loc2x, loc2y, rand3, rand4);
    this.obstacle3 = new Rectangle(loc3x, loc3y, rand5, rand6);
    this.obstacle4 = new Rectangle(loc4x, loc4y, rand7, rand8);
    this.obstacle5 = new Rectangle(loc5x, loc5y, rand9, rand10);
//    this.obstacle.add(new Rectangle(200, 240, SIZE, SIZE));

    // Initial direction
    this.direction = Direction.RIGHT;
    setFocusable(true);  // Give snake window immediate focus
  }

  /**
   * Listen for keyboard input
   */
  public void keyPressed(KeyEvent e) {
    int code = e.getKeyCode();

    if (code == KeyEvent.VK_RIGHT) {
      this.direction = Direction.RIGHT;
    }
    
    if (code == KeyEvent.VK_LEFT) {
      this.direction = Direction.LEFT;
    }
    
    if (code == KeyEvent.VK_UP) {
      this.direction = Direction.UP;
    }
    
    if (code == KeyEvent.VK_DOWN) {
      this.direction = Direction.DOWN;
    }
  }

  public void keyTyped(KeyEvent e) { /* Empty */ }
  public void keyReleased(KeyEvent e) { /* Empty */ }

  /**
   * Draw each object to the screen
   */
  public void paint(Graphics g) {
    // Clear the screen
    g.setColor(Color.WHITE);
    g.fillRect(0, 0, this.getWidth(), this.getHeight());

    // Draw the snake's body segments
    g.setColor(Color.BLACK);
    for (Rectangle segment : this.snake) {
      g.fillRect(segment.x, segment.y, SIZE, SIZE);
    }

    // Draw the pellet
    g.setColor(Color.RED);
    g.fillRect(pellet.x, pellet.y, SIZE, SIZE);
    
    
    
    // Draw the obstacles (5 of random size and location)
    g.setColor(Color.ORANGE);
    g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height); 
    g.fillRect(obstacle2.x, obstacle2.y, obstacle2.width, obstacle2.height);
    g.fillRect(obstacle3.x, obstacle3.y, obstacle3.width, obstacle3.height);
    g.fillRect(obstacle4.x, obstacle4.y, obstacle4.width, obstacle4.height);
    g.fillRect(obstacle5.x, obstacle5.y, obstacle5.width, obstacle5.height);
    // This took so long to implement a working variable location and size solution its not even funny
//    g.fillRect(loc3x, loc3y, rand5, rand6);
//    g.fillRect(loc4x, loc4y, rand7, rand8);
//    g.fillRect(loc5x, loc5y, rand9, rand10);
//    ;
  }
  

  /**
   * The main game loop
   */
  public void run() {

    boolean running = true;
    while (running) {

      // Sleep for a moment
      try {
        Thread.sleep(250);
      } catch(Exception e) {
        e.printStackTrace();
      }

      // Get the current head segment
      Rectangle head = this.snake.getFirst();
      int newX = head.x;
      int newY = head.y;

      // Use the current head and direction to find
      // the coordinates of the new head segment
      if (this.direction == Direction.RIGHT) {
        newX += SIZE; // Move one square right
      } else if (this.direction == Direction.LEFT) {
        newX -= SIZE; // Move one square left
      } else if (this.direction == Direction.UP) {
        newY -= SIZE; // Move one square up
      } else if (this.direction == Direction.DOWN) {
        newY += SIZE; // Move one square down
      }

      // Put the new head segment on the front of the list
      Rectangle newHead = new Rectangle(newX, newY, SIZE, SIZE);
      this.snake.addFirst(newHead);
      
      

      // If the snake does not eat the pellet, remove the tail
      if (!head.intersects(pellet)) {
        this.snake.removeLast();
      }
      if (head.intersects(pellet)) {
    	  System.out.println("Head has intersected pellet");
      }
      if (head.intersects(obstacle) || head.intersects(obstacle2) || head.intersects(obstacle3)
    		  || head.intersects(obstacle4) || head.intersects(obstacle5)) {
    	  System.out.println("Head has intersected obstacle");
    	  running = false;
      }
      
      
      // Check for self-collision
      for (Rectangle segment : this.snake) {
        if (segment != head && head.intersects(segment)) {
          running = false;
        }
        }
      
      


      // Draw
      repaint();
    }
  }

  /**
   * Main
   */
  public static void main(String[] args) {
    // Construct the driver object
    Snake game = new Snake();

    // Create a JFrame and attach the driver to it
    JFrame frame = new JFrame();
    frame.add(game);
    frame.pack();
    frame.setVisible(true);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Call the run method -- this is the main game loop
    game.run();
  }
}