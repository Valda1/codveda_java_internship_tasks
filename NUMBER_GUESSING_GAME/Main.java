import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int x = random.nextInt(1, 11);

        System.out.println("The Number Guessing Game!");
        System.out.println("______________________");
        System.out.println("Guess the number between 1 and 10.");

        for(int i = 1; i <= 5; i++){
            System.out.println("Attempt " + i + " of 5. Enter your guess:");

            while(true){
                if(scanner.hasNextInt()){
                    int number = scanner.nextInt();

                    if(number >= 1 && number <= 10){
                        if(x == number){
                            System.out.println("Congratularions! You've guessed the number corectlly!");
                        }else if(x > number){
                            System.out.println("Sorry! Your guess is too low. Try again!");
                        }else if(x < number){
                            System.out.println("Sorry! Your guess is too high. Try again!");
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

        System.out.println("The correct number was " + x + "!");

        scanner.close();
        
        
    }
    
}
