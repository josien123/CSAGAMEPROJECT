import java.util.ArrayList;

public class NonPlayableCharacter extends Character{

  private String mood;
  //private 

  public NonPlayableCharacter() {
    this.setName("Unknown");
    this.mood = "Helpful";
  }

  public NonPlayableCharacter(String mood) {
    this();
    this.mood = mood;
  }

  public void setMood(String mood){
    this.mood = mood;
  }

  // have to figure out arraylist

  public String getMood() {
    return this.mood;
  } 
}