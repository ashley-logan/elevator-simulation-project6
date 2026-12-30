// Author: Ashley Logan
// ElevatorAL.java
//
// This program simulates riding an elevator up and down floors,
// ending once the user returns to the lobby

import java.text.DecimalFormat;
import java.util.Scanner;

public class ElevatorAL {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int numFloors = 0;           // total number of floors
    int floor = 1;               // current floor, start at 1
    int maxFloor = 1;            // highest floor reached start at 1
    int numTrips = 0;            // total number of elevator trips
    int totalFloors = 0;         // total number of floors traveled
    boolean backAtLobby = false; // if the rider has returned to the lobby
    String stopsMade = "";       // sequence floors stopped at as a string

    // BEGIN ELEVATOR SETUP
    /* Input loop:
      prompts user for number of floors, reprompting until a valid integer is
      provided valid input is any integer greater than 1
    */
    do {
      System.out.println("How many floors does the building have?");
      if (scan.hasNextInt()) { // user input an integer
        numFloors = scan.nextInt();
        scan.nextLine();
        if (numFloors < 2) { // HANDLE ERROR: user integer is out of range
          System.out.println("The building must have at least 2 floors.");
        }
      } else { // HANDLE ERROR: user didn't input an integer
        scan.nextLine();
        System.out.println("Enter an integer number of floors.");
      }

    } while (numFloors < 2);
    // END ELEVATOR SETUP
    // --------------------------
    // BEGIN ELEVATOR RIDE
    System.out.println();
    System.out.println("The elevator starts in the lobby on floor " + floor +
                       " of " + numFloors + ".");
    System.out.println();

    while (!backAtLobby) {
      int newFloor = 0;
      boolean validFloor;
      do {
        validFloor = false;
        System.out.println("You are on floor " + floor +
                           ". Which floor would you like to go to?");
        if (scan.hasNextInt()) { // user input an integer
          newFloor = scan.nextInt();
          scan.nextLine();
          validFloor = true;
          if ((newFloor < 1) ||
              (newFloor >
               numFloors)) { // HANDLE ERROR: user integer is out of range
            validFloor = false;
            System.out.println("Enter a floor between 1 and " + numFloors +
                               ".");
          }
          // HANDLE ERROR: elevator is already at destination floor
          if (newFloor == floor) {
            validFloor = false;
            System.out.println("You are already on floor " + floor + ".");
          }
        } else { // HANDLE ERROR: user didn't input an integer
          scan.nextLine();
          System.out.println("Enter an integer floor number.");
        }
      } while (!validFloor);

      String tripOutput = ""; // floors stopped at during trip as a string
      // collect floors into output string for downward trip
      if (newFloor < floor) {
        tripOutput = "Going down: ";
        for (int i = floor - 1; i > newFloor; i--) {
          tripOutput += i + " ";
        }
      } else { // collect floor into output string for upward trip
        tripOutput = "Going up: ";
        for (int i = floor + 1; i < newFloor; i++) {
          tripOutput += i + " ";
        }
      }
      tripOutput += newFloor; // add final floor without trailing space

      // update variables
      totalFloors += Math.abs(newFloor - floor); // increment by floors traveled
      floor = newFloor;                     // update floor to destination floor
      numTrips++;                           // increment number of trips by 1
      maxFloor = Math.max(maxFloor, floor); // update max floor reached

      // add floor to stopsMade string, no initial comma needed for first trip
      if (numTrips == 1) {
        stopsMade += floor;
      } else {
        stopsMade += ", " + floor;
      }

      System.out.println(tripOutput);
      System.out.println("Arrived at floor " + floor + ".");
      System.out.println();
      // rider is back at lobby after at least 1 trip
      backAtLobby = ((numTrips > 0) && (floor == 1));
    }
    // END ELEVATOR RIDE
    // ------------------
    // SUMMARY OUTPUT
    DecimalFormat fmt = new DecimalFormat("0.0");
    System.out.println("Back in the lobby after " + numTrips + " trips.");
    System.out.println(totalFloors + " floors traveled, an average of " +
                       fmt.format((double)totalFloors / (double)numTrips) +
                       " floors per trip.");
    System.out.println("Highest floot reached: " + maxFloor);
    System.out.println("Stops made: " + stopsMade);
    // END SUMMARY
  }
}
