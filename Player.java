import java.util.HashMap;

/**
 * Write a description of class Player here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Player
{
    // instance variables - replace the example below with your own
    private Room currentRoom;
    private String name;
    private HashMap<String, Item> items;
    private int weightLimit;
    private int currentWeight; 
    /**
     * Constructor for objects of class Player
     */
    public Player(String name)
    {
        this.name = name;
        items = new HashMap<>();
        weightLimit = 20;
        currentWeight = 0; 
    }

    public String use(String description) {
        if(description.contains("key")) {
            return useKey(description);
        }

        return "how do you use a " + description + "?";
    }

    private String useKey(String description) {
        Item key = getItem(description);
        if(key == null) {
            return "You don't have a " + description;
        }

        for(Room nextRoom : currentRoom.neighbors()) {
            if(nextRoom.isLocked()) {
                return nextRoom.unlock(key);
            }
        }

        return "There were no doors to unlock";
    }

    public void addItem(String key, Item item)
    {
        items.put(key, item); 
    }

    public Item getItem(String description)
    {
        return items.get(description); 
    }

    public void removeItem(String description)
    {
        items.remove(description); 
    }

    public String getItemString()
    {
        String message = "Inventory:";
        for(Item it: items.values())
        {
            message += "\n  " + it;
        }
        return message;
    }

    public int totalWeight()
    {
        int sum = 0;
        for(Item it: items.values())
        {
            sum += it.getWeight();
        }

        return sum;
    }

    public String take(String description)
    {
        Item it = currentRoom.getItem(description);
        if(it != null) {
            int itemWeight = it.getWeight(); 
            int totalWeight = totalWeight(); 
            if(totalWeight + itemWeight <= weightLimit) {
                addItem(description, it);
                currentRoom.removeItem(description); 
                return "You have taken the " + description;
            }
            else {
                return "You can't carry anymore items."; 
            }
        }
        else {
            return "Can't find " + description + " here."; 
        }
    }

    public String eat(String description)
    {
        Item it = currentRoom.getItem(description);
        currentRoom.removeItem(description);
        weightLimit += 20;
        return "You now feel stronger after eating the cookie";
    }

    public String drop(String description)
    {
        Item it = getItem(description);

        currentRoom.addItem(description, it);
        removeItem(description);
        return "You have dropped the " + description;
    }

    public void setRoom(Room room)
    {
        currentRoom = room;
    }

    public Room getRoom()
    {
        return currentRoom;
    }
}
