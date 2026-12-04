public class VirtualPet {

private String name; 
private int hunger; 
private int happiness; 

public VirtualPet(String n) {
name = n; 
hunger = 5; 
happiness = 5; 
}

public VirtualPet(String n, int h, int happy) {
name = n; 
hunger = h; 
happiness = happy;  
}

public String getName() {
	return name; 
}
public int getHunger() {
	return hunger; 
}
public int getHappiness() {
	return happiness; 
}
public void feed() {
	hunger -= 3; 
	if (hunger < 0) {
		hunger = 0; 
	}
}
public void play() {
	happiness += 2; 
	hunger += 1; 
	
	if (happiness > 10) {
		happiness = 10; 
	}
	if (hunger > 10) {
		hunger = 10; 
	}
}
public boolean isHappy() {
return happiness >= 7 && hunger <= 4; 
}
public String toString () {
return name + "(hunger " + hunger + ", happiness " + happiness + ")"; 
}
}





