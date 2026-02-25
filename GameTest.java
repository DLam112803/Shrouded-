import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

/**
 * GameTest - a class to test the zuul game engine.
 *
 * @author  William H. Hooper
 * @version 2018-11-19
 */
public class GameTest
{
    private Game game1;
    private Console console1; 

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
        System.out.println("\f");
        game1 = new Game();
        console1 = new Console(game1);
        String message = game1.readMessages();
        System.out.print(message + "> ");
    }

    @Test
    public void start()
    {
        assertEquals(false, game1.finished());
    }

    @Test
    public void map()
    {
        assertEquals(true, console1.testCommand("go west", "tree"));
        assertEquals(true, console1.testCommand("go east", "nighttime"));
        
        assertEquals(true, console1.testCommand("go east", "shack"));
        assertEquals(true, console1.testCommand("go west", "nighttime"));
        
        assertEquals(true, console1.testCommand("go south", "river"));
        assertEquals(true, console1.testCommand("go south", "along"));
        assertEquals(true, console1.testCommand("go south", "end"));
        assertEquals(true, console1.testCommand
        ("take key", "taken the key"));
        
        console1.testCommand("go north");
        console1.testCommand("go north");
        assertEquals(true, console1.testCommand("go north", "nighttime"));
        console1.testCommand("use key");
        assertEquals(true, console1.testCommand("go north", "car"));
    }

    @Test
    public void drop() 
    {
        console1.testCommand("go east", "shack");
        console1.testCommand("take cookie");
        assertEquals(true, console1.testCommand("items", "cookie"));
        console1.testCommand("drop cookie");
        assertEquals(true, console1.testCommand("items", ""));
    }
    
    @Test
    public void Items()
    {
        assertEquals(true, console1.testCommand("go west", "tree"));
        assertEquals(true, console1.testCommand("go east", "nighttime"));
        
        console1.testCommand("go east", "shack");
        console1.testCommand("take cookie");
        console1.testCommand("take skull");
        console1.testCommand("take flashlight");
        assertEquals(true, console1.testCommand("go west", "nighttime"));
        
        assertEquals(true, console1.testCommand("go south", "long"));
        assertEquals(true, console1.testCommand("go south", "along"));
        assertEquals(true, console1.testCommand("go south", "end"));
        console1.testCommand("take key");
        
        assertEquals(true, console1.testCommand("items", "cookie"));
        assertEquals(true, console1.testCommand("items", "broken"));
        assertEquals(true, console1.testCommand("items", "flashlight"));
        assertEquals(true, console1.testCommand("items", "key"));
        
        console1.testCommand("go north");
        console1.testCommand("go north");
        assertEquals(true, console1.testCommand("go north", "nighttime"));
    }
    
    @Test
    public void noDoor()
    {
        console1.testCommand("go east");
        assertEquals(true, console1.testCommand("go east", "no door!"));
    }

    @Test
    public void quit()
    {
        console1.testCommand("quit");
        assertEquals(true, game1.finished());
        assertEquals(false, console1.testCommand("go North", "doorway"));
        assertEquals(true, console1.testCommand("anything", "game is over"));
    }

    @Test
    public void tree()
    {
        assertEquals(true, console1.testCommand("go west", "tree"));
    }

    @Test
    public void river()
    {
        assertEquals(true, console1.testCommand("go south", "river"));
    }

    @Test
    public void help()
    {
        String string1 = console1.getResponse("help");
        assertNotNull(string1);
        assertEquals(true, string1.contains("go"));
        assertEquals(true, string1.contains("quit"));
        assertEquals(true, string1.contains("help"));
        assertEquals(true, string1.contains("use"));
        assertEquals(true, string1.contains("look"));
    }
    
    @Test
    public void back() 
    {
        assertEquals(true, console1.testCommand("go south", "river"));
        assertEquals(true, console1.testCommand("back", "nighttime"));
    }
}




