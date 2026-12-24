import java.util.Scanner;
import java.security.SecureRandom;
class PasswordGenerator{
    SecureRandom rand = new SecureRandom();

    public String generate(int length,boolean useUpper,boolean useSymbols,boolean useDigits,String word){
        
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String symbols = "!@#$%@^&*_@-+=?";
        
        String passGenerated;
        StringBuffer sb = new StringBuffer(20);
        sb.append(word);
        while(sb.length()<length){
            int digit = rand.nextInt(10);
            // Random lower 
            char randomlower = lower.charAt(rand.nextInt(lower.length()));
            sb.append(randomlower);
            
            // Random Uppper 
           if(useUpper == true && sb.length()<length){
            char randomUpper =upper.charAt(rand.nextInt(upper.length()));
            sb.append(randomUpper);
           }
           // Random Symbols
           if(useSymbols == true && sb.length()<length){
            char randomSymbols = symbols.charAt(rand.nextInt(symbols.length()));
            sb.append(randomSymbols);
           }
           // Random digits
           if (useDigits == true && sb.length()<length) {
            sb.append(digit);
           }

        }
        
        int start = word.length();
        int end = sb.length()-start;
        for(int i = start;i<sb.length();i++){
            int j = start + rand.nextInt(end);

            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);


        }
        passGenerated = sb.toString();

        return passGenerated;


    }
    public String generate(){
        return generate(8,true,true,true,"");
    }

    

}
public class Pass{
    public static void main(String[] args) {
        // 
        
        int length;
        boolean useUppers,useSymbols,useDigits, useWords;
        PasswordGenerator  A = new PasswordGenerator();
        // Taking choice 
        Scanner input = new Scanner(System.in);
        System.out.println("1. Default (8 chars, all types, no word)");
        System.out.println("2. Custom");
        System.out.print("Choose option (1/2): ");
        int choice = Integer.parseInt(input.nextLine().trim());
        
        // defualt choice (method will be overloaded)
       
        if (choice == 1){
            System.out.println("Generating....");
            System.out.println("");
            System.out.println("Here are 3 default password options:");
            for (int i = 1; i <= 3; i++)
            {
                System.out.println(i + "> " + A.generate());
            }
        }
        // Customized choice 
        else{
            System.out.print("Enter the length of the password : ");
            length  = Integer.parseInt(input.nextLine().trim());
            System.out.print("Include upper case (Y/N) :");
            useUppers = input.nextLine().trim().equalsIgnoreCase("y");
            System.out.print("Include Symbols (Y/N) :");
            useSymbols = input.nextLine().trim().equalsIgnoreCase("y");
            System.out.print("include Digits (Y/N) :");
            useDigits = input.nextLine().trim().equalsIgnoreCase("y");
            System.out.print("Want to include any words (Y/N) :");
            useWords = input.nextLine().trim().equalsIgnoreCase("y");
            String word = "";
            if (useWords == true) {
                System.out.println("Enter the word :");
                word = input.nextLine();
                // creating First letter of the word in Uppercase
                word = word.substring(0, 1).toUpperCase() + word.substring(1);
            }
             System.out.println("Generating....");
            System.out.println("");
            
            System.out.println("Here are 3 Password options for you :");
            for (int i = 1; i <= 3; i++)
            {
                System.out.println(i + "> " + A.generate(length,useUppers,useSymbols,useDigits,word));
            }
            
        }
        
        input.close();

    }
}