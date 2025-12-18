import java.util.ArrayList;

public class Location {
    
// Private instance variables
    
    private String name;
    private String description;
    private ArrayList<String> items; // Using String for simplicity, or change to Item class
    private boolean hasNPC;
    private NonPlayableCharacter npc;

// Constructor
    public Location(String name, String description) {
        this.name = name;
        this.description = description;
        this.items = new ArrayList<>();
        this.hasNPC = false;
        this.npc = new NonPlayableCharacter();
    }

// Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
      this.name = name;
    }
  
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
      this.description = description;
    }

    public boolean checkIfItemExists(String item){
      return items.contains(item);
    }
  
// Inventory management methods
    public void addItem(String item) {
        items.add(item);
    }

    public boolean removeItem(String item) {
        return items.remove(item);
    }
    
    public String getItemsString() {
        if (items.isEmpty()) {
            return "nothing cool";
        }
        return "items: " + items.toString();
    }

    public void setNonPlayableCharacter(NonPlayableCharacter npc) {
      this.npc = npc;
    }

    public NonPlayableCharacter getNonPlayableCharacter() {
      return npc;
    }
  
    // The toString method - vital for the console display!
    @Override
    public String toString() {
        return "\nYou are at " + this.name + ".\n" + this.description + "\nYou see " + getItemsString();
    }
}

