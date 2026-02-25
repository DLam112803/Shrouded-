
/**
 * Write a description of class Item here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Item
{
    private String description; 
    private int weight; 
    /**
     * Constructor for objects of class Item
     */
    public Item(String description, int weight)
    {
        this.description = description;
        this.weight = weight; 
    }

    public int getWeight()
    {
        return weight;
    }
    
    public String toString()
    {
        return description + 
        "\nIt weighs roughly " + weight + " oz."; 
    }
}
