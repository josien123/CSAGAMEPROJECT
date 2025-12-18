import java.util.ArrayList;

public class Player extends Character{

//variables
  
  private int health;
  private ArrayList<String> satchelItems;

//constructors
  
  public Player() {
    this.setName("Zelda");
    this.health = 100;
    this.satchelItems = new ArrayList<String>();
  }

  public Player(String name) {
    this();
    this.setName("Zelda");
  }

//getters and setters
  
  public void setHealth(int health){
    this.health = health;
  }

  public void addToSatchel(String item) {
    satchelItems.add(item);
  }

  public boolean removeFromSatchel(String item) {
    return satchelItems.remove(item);
  }

  public boolean checkIfInSatchel(String item){
    return satchelItems.contains(item);
  }

  public void getInventory() {
    System.out.println("Inventory: " + satchelItems);
  }

  public int getHealth() {
    return this.health;
  }

  public String checkStatus() {
    return "Your health is: " + health + "/100";
  }

  
}