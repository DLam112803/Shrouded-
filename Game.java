/**
 *  This class is the main class of the "World of Zuul" application. 
 *  "World of Zuul" is a very simple, text based adventure game.  Users 
 *  can walk around some scenery. That's all. It should really be extended 
 *  to make it more interesting!
 * 
 *  To play this game, create an instance of this class and call the "play"
 *  method.
 * 
 *  This main class creates and initialises all the others: it creates all
 *  rooms, creates the parser and starts the game.  It also evaluates and
 *  executes the commands that the parser returns.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 2016.02.29
 */

public class Game 
{
    private Parser parser;
    //private Room currentRoom;
    private Room previousRoom;
    private Player david;    
    /**
     * Create the game and initialise its internal map.
     */
    public Game() 
    {
        david = new Player("David");
        createRooms();
        parser = new Parser();
    }

    /**
     * Create all the rooms and link their exits together.
     */
    private void createRooms()
    {
        Room nowhere, tree, car, riverStart, riverMiddle, riverEnd, shack;

        nowhere = new Room("It is nighttime with only tall trees around you and\n" 
            + "howling in the distance.");
        tree = new Room("A large hollow tree that has collapsed, but it seems\n"
            + "something could be in it.");
        car = new Room("Your car parked.");

        riverStart = new Room("A long stretching river that seems to go throughout\n"
            + "the whole forest.");
        riverMiddle = new Room("You follow along the river in river in hopes of\n"
            + "finding something.");
        riverEnd = new Room("You have come to the end of the long stretching river.\n"
            + "It ends off with a cliffside waterfall.");
        shack = new Room("A dilapidated shack that could fall apart at any moment.");

        Item oldFlashlight, key, oddStick, brokenSkull, magicalCookie;
        oldFlashlight = new Item("an old rusty flashlight that is broken", 10);
        magicalCookie = new Item("A glowing cookie", 1);
        key = new Item("An old rusty key.", 1);
        brokenSkull = new Item("A skull that had its roof seemingly bitten off", 24);

        shack.addItem("skull", brokenSkull); 
        riverEnd.addItem("key", key);
        shack.addItem("flashlight", oldFlashlight);
        shack.addItem("cookie", magicalCookie); 

        nowhere.setExit("north", car);
        nowhere.setExit("south", riverStart);
        nowhere.setExit("west", tree);
        nowhere.setExit("east", shack);

        car.setExit("south", nowhere);

        tree.setExit("east", nowhere);
        shack.setExit("west", nowhere);
        riverStart.setExit("north", nowhere);
        riverStart.setExit("south", riverMiddle);

        riverMiddle.setExit("north", riverStart);
        riverMiddle.setExit("south", riverEnd);

        riverEnd.setExit("north", riverMiddle);
        car.lock(key);
        david.setRoom(nowhere);
    }

    /**
     * Print out the opening message for the player.
     */
    private void printWelcome()
    {
        println();
        println("Welcome to Shrouded!");
        println("Shrouded is an adventure where you try to leave the forest.");
        println("Type 'help' if you need help.");
        println();
        Room currentRoom = david.getRoom();
        println(currentRoom.getLongDescription());
    }

    public void printLocationInfo()
    {
        Room currentRoom = david.getRoom();
        println(currentRoom.getLongDescription());
    }

    /**
     * Given a command, process (that is: execute) the command.
     * @param command The command to be processed.
     * @return true If the command ends the game, false otherwise.
     */
    private void processCommand(Command command) 
    {
        if(command.isUnknown()) {
            println("I don't know what you mean...");
            return;
        }

        String commandWord = command.getCommandWord();
        if (commandWord.equals("help")) {
            printHelp();
        }
        else if (commandWord.equals("go")) {
            goRoom(command);
        }
        else if (commandWord.equals("use")) {
            use(command); 
        }
        else if (commandWord.equals("look")) {
            look();
        }
        else if (commandWord.equals("back")) {
            back();
        }
        else if (commandWord.equals("take")) {
            take(command);
        }
        else if (commandWord.equals("items")) {
            items();
        }
        else if (commandWord.equals("eat")) {
            eat(command);
        }
        else if (commandWord.equals("drop")) {
            drop(command);
        }
        else if (commandWord.equals("quit")) {
            quit(command);
        }

    }

    // implementations of user commands:

    private void use(Command command) {
        if(!command.hasSecondWord()) {
            println("Use what?"); 
            return; 
        }
        println(david.use(command.getSecondWord()));
    }

    private void take(Command command) 
    {
        if(!command.hasSecondWord()) {
            println("Take what?");
            return;
        }

        println(david.take(command.getSecondWord()));
    }

    private void drop(Command command) 
    {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            println("Take what?");
            return;
        }

        println(david.drop(command.getSecondWord()));

    }

    private void back()
    {
        if (previousRoom == null) {
            println("There is no previous room to go back to.");
            return;
        }
        Room currentRoom = david.getRoom();
        david.setRoom(previousRoom);
        previousRoom = currentRoom;
        println(david.getRoom().getLongDescription());
    }

    private void items()
    {
        println(david.getItemString());
    }

    private void eat(Command command) 
    {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            println("Eat what?");
            return;
        }

        println(david.eat(command.getSecondWord()));
    }

    /**
     * Print out some help information.
     * Here we print some stupid, cryptic message and a list of the 
     * command words.
     */
    private void printHelp() 
    {
        println("You are lost. You are alone. You wander");
        println();
        println("Your command words are:");
        println(parser.userCommands()); 
    }

    private void goRoom(Command command) 
    {
        if(!command.hasSecondWord()) {
            println("Go where?");
            return;
        }
        Room currentRoom = david.getRoom();
        String direction = command.getSecondWord();
        Room nextRoom = currentRoom.getExit(direction); 

        if (nextRoom == null) {
            println("There is no door!");
            return;
        }

        if (nextRoom.isLocked()) {
            println("The gate out to your car is locked!");
            return;
        }
        
        previousRoom = david.getRoom();
        currentRoom = nextRoom;
        david.setRoom(currentRoom);
        println(currentRoom.getLongDescription());
    }

    /** 
     * "Quit" was entered. Check the rest of the command to see
     * whether we really quit the game.
     * @return true, if this command quits the game, false otherwise.
     */
    private void quit(Command command) 
    {
        if(command.hasSecondWord()) {
            println("Quit what?");
            return;
        }

        wantToQuit = true;
    }

    private void look()
    {
        Room currentRoom = david.getRoom();
        System.out.println(currentRoom.getLongDescription());
    }
    /****************************************************************
     * If you want to launch an Applet
     ****************************************************************/

    /**
     * @return an Image from the current room
     * @see Image
     */
    public String getImage()
    {
        Room currentRoom = david.getRoom();
        return currentRoom.getImage();
    }

    /**
     * @return an audio clip from the current room
     * @see AudioClip
     */
    public String getAudio()
    {
        Room currentRoom = david.getRoom();
        return currentRoom.getAudio();
    }

    /****************************************************************
     * Variables & Methods added 2018-04-16 by William H. Hooper
     ****************************************************************/

    private String messages;
    private boolean wantToQuit;

    /**
     * Initialize the new variables and begin the game.
     */
    private void start()
    {
        messages = "";
        wantToQuit = false;
        printWelcome();
    }

    /**
     * process commands or queries to the game
     * @param input user-supplied input
     */
    public void processInput(String input)
    {
        if(finished()) {
            println("This game is over.  Please go away.");
            return;
        }

        Command command = parser.getCommand(input);
        processCommand(command);
    }

    /**
     * clear and return the output messages
     * @return current contents of the messages.
     */
    public String readMessages()
    {
        if(messages == null) {
            start();
        }
        String oldMessages = messages;
        messages = "";
        return oldMessages;
    }

    /**
     * @return true when the game is over.
     */
    public boolean finished()
    {
        return wantToQuit;
    }

    /**
     * add a message to the output list.
     * @param message the string to be displayed
     */
    private void print(String message)
    {
        messages += message;
    }

    /**
     * add a message to the output list, 
     * followed by newline.
     * @param message the string to be displayed
     * @see readMessages
     */
    private void println(String message)
    {
        print(message + "\n");
    }

    /**
     * add a blank line to the output list.
     */
    private void println()
    {
        println("");
    }
}
