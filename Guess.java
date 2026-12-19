import  java.util.Scanner;
import  java.util.Random;
class GuessGame
{
    public void run()
    {
        int turn = 0;
        int guess =0;
        Random num =  new Random();
        int target = num.nextInt(1,101);

        Scanner input = new Scanner(System.in);
        do 
        {
            System.out.print("Enter the number (1-100) :");
            guess = input.nextInt(); 
            if(target>guess)
            {
                System.out.println("higher");
            }
            else if(target < guess)
            {
                System.out.println("lower");
                
            } 
            turn++;  
        }while (target !=guess);
        System.out.println("You Won! N of turns -->" + turn);
        input.close();
    }

}
public class Guess
{
    public static void main(String[] args) 
    {
        


        
        
        GuessGame g = new GuessGame();
        g.run();
        
        


        
    }
}