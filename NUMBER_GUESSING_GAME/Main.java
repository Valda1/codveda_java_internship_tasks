import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int x = random.nextInt(1, 11);

        System.out.println("The Number Guessing Game!");
        System.out.println("______________________");
        System.out.println("Guess the number between 1 and 10: ");

        while(true){
            if(scanner.hasNextInt()){
                int number = scanner.nextInt();

                if(number >= 1 && number <= 10){
                    if(x == number){
                        System.out.println("Congratularions! You've guessed the number corectlly!");
                    }else if(x > number){
                        System.out.println("Sorry! Your guess is too low. The correct number was " + x + ". Try again!");
                    }else if(x < number){
                        System.out.println("Sorry! Your guess is too high. The correct number was " + x + ". Try again!");
                    }
                    break;
                }else{
                    System.out.println("Please enter a number between 1 and 10!");
                }
            }else{
                System.out.println("Ivalid input! Please enter a number.");
                scanner.next(); //Discard invalid input
            }
        }
        
        
    }
    
}
