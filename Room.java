import java.util.HashMap;
import java.util.Collection;


/**
 * Class Room - a room in an adventure game.
 *
 * This class is part of the "World of Zuul" application. 
 * "World of Zuul" is a very simple, text based adventure game.  
 *
 * A "Room" represents one location in the scenery of the game.  It is 
 * connected to other rooms via exits.  The exits are labelled north, 
 * east, south, west.  For each direction, the room stores a reference
 * to the neighboring room, or null if there is no exit in that direction.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 2016.02.29
 */
public class Room 
{
    public String description;
    private String imageName;
    private String audioName;
    
    private HashMap<String, Room> exits;
    private HashMap<String, Item> items;
    
    private Item lock;
    
    /**
     * Create a room described "description". Initially, it has
     * no exits. "description" is something like "a kitchen" or
     * "an open court yard".
     * @param description The room's description.
     */
    public Room(String description) 
    {
        this.description = description;
        exits = new HashMap<>();
        items = new HashMap<>();
        lock = null;
    }

    public boolean isLocked()
    {
        return lock != null;
    }
    
    public void lock(Item it)
    {
        lock = it;
    }
    
    public String unlock(Item key)
    {
        if(lock == key) {
            lock = null;
            return "You have unlocked the gate!";
        }
        
        return key + " doesn't fit this lock.";
    }
    
    public Collection<Room> neighbors() {
        return exits.values();
    }
    
    public void addItem(String key, Item item) {
        items.put(key, item); 
    }
    
    public Item getItem(String key) {
        return items.get(key); 
    }
    
    public String getItemString() {
        String message = ""; 
        for(Item it : items.values()) {
            message += "\nYou see " + it;
        }
        return message; 
    }
    
    public void removeItem(String key) 
    {
        items.remove(key); 
    }
    
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor); 
    }
    
    public String getLongDescription()
    {
        return getDescription() + "\n"
        + getExitString() + getItemString();
    }
    
    public String getExitString() {
        String message = "Exits:"; 
        for(String d : exits.keySet()) {
            message += " " + d;
        }
        return message; 
    }
    
    /**
     * @return The description of the room.
     */
    public String getDescription()
    {
        return description;
    }
    
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
    
    /*************************************************************
     * added by William H. Hooper, 2006-11-28
    *************************************************************/
    /**
     * @return a String, which hopefully contains the file name
     * of an Image file.
     */
    public String getImage()
    {
        return imageName;
    }
    
    /**
     * associate an image with this room
     * @param filename a String containing a file.
     * The file <b>must</b> reside in the media directory, 
     * and must be in a format viewable in the Java AWT.
     * Readable formats include: 
     * PNG, JPG (RGB color scheme only), GIF
     */
    public void setImage(String filename)
    {
        imageName = "media/" + filename;
    }
    
    /**
     * @return a String, which hopefully contains the file name
     * of an audio file.
     */
    public String getAudio()
    {
        return audioName;
    }
    
    /**
     * associate an audio clip with this room
     * @param filename a String containing a file.
     * The file <b>must</b> reside in the media directory, 
     * and must be in a format palyable in the Java AWT.
     * Readable formats include: 
     * WAV, AU.
     */
    public void setAudio(String filename)
    {
        audioName = "media/" + filename;
    }
}
