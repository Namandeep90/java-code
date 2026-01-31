
// Program to check if I can go for a movie or not

import java.util.Scanner;
public class MovieDecision {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // taking inputs from user
        System.out.print("Enter the temperature in Celsius : ");
        int temperature = sc.nextInt();
        sc.nextLine(); 
        
        System.out.print("Enter the movie genre: ");
        String genre = sc.nextLine();
        
        System.out.print("Is your parents ready? (true or false): ");
        boolean parentsReady = sc.nextBoolean();
        sc.nextLine();
        
        System.out.print("Enter the director name: ");
        String director = sc.nextLine();
        
        // checking conditions one by one
        if (temperature > 25) {
            System.out.println("Yes, I can go for the movie because temperature is good.");
        } 
        else if (genre.equalsIgnoreCase("thriller")) {
            System.out.println("Yes, I can go for the movie because genre is thriller.");
        } 
        else if (parentsReady) {
            System.out.println("Yes, I can go for the movie because my parents is ready.");
        } 
        else if (director.equalsIgnoreCase("Nolan")) {
            System.out.println("Yes, I can go for the movie because director is Nolan.");
        } 
        else {
            System.out.println("No, I cannot go for the movie.");
        }
        
        sc.close();
    }
}