public class Elevator {

private int topFloor; 
private int currentFloor; 
private int floorsTravelled;

public Elevator(int topFloor) {
	this.topFloor = topFloor; 
	currentFloor = 1; 
	floorsTravelled = 0; 
}

public int getCurrentFloor() {
	return currentFloor; 
}
public int getFloorsTravelled() {
	return floorsTravelled; 
}

public boolean goTo(int floor) {
	if (floor >= 1 && floor <= topFloor && floor != currentFloor) {
		int distance = Math.abs(floor - currentFloor); 
		floorsTravelled +=distance; 
		currentFloor = floor; 
		return true; 
	}
	return false; 
}
public String toString() {
	return "Floor " + currentFloor + " of " + topFloor; 
}
}
