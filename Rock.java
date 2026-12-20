import java.util.Scanner;
import java.util.Random;
class RockGame {
    public void  run(){
        String computerChoice  ="0";
        
        Random num = new Random();
        int wins = 0;
        int looses = 0;
        int tie = 0;
        
        // User input
        Scanner input = new Scanner(System.in);
        String userChoice;
        

        do{
            // Computer choice
            int ran = num.nextInt(1,4);
            switch (ran){
                case 1 -> computerChoice = "ROCK";
                case 2 -> computerChoice = "PAPER";
                case 3 -> computerChoice = "SCISSOR";
            }
            // user input

            System.out.println("Enter your choice (rock,paper,scissor)  or (Quit) to Exit:");
            userChoice = input.next().toUpperCase();
            // conditions
            if(userChoice.equals("QUIT")){
                System.out.println("Thanks for playing !");
                break;
            }
        
            else if (!userChoice.equals("ROCK")&& !userChoice.equals("PAPER")&& !userChoice.equals("SCISSOR")) {
                System.out.println("You hava Entered a invalid input..");
                continue;
            }
            else if ((userChoice.equals("ROCK") && computerChoice.equals("SCISSOR")) || (userChoice.equals("PAPER") && computerChoice.equals("ROCK")) || (userChoice.equals("SCISSOR") && computerChoice.equals("PAPER"))) {
                System.out.println("You choose:" +userChoice + " Computer chooses: " + computerChoice + "--> You Won!" );
                wins++;
                
            }
            else if(userChoice.equals(computerChoice)){
                System.out.println("You choose: " + userChoice + " Computer chooses: " + computerChoice + " --> TIE!" );
                tie++;
                
            }
            else {
                System.out.println("You choose :" + userChoice + " Computer chooses: " + computerChoice + "--> You Lose!" );
                looses++;

            }
            System.out.println("Wins =  " + wins + " \tLosses = " + looses + " \tTie =  " + tie  );
            System.out.println("");

            
        }while(true);
        input.close();

        



        
    }
}
public class Rock{
    public static void main(String[] args) {
        
        
       
        
        RockGame g1 = new RockGame();
        g1.run();
        
        
        
    }
}