import java.util.*;
class GuessGame{
    public static void main(String Tin[]) {
        Scanner pen = new Scanner(System.in);
        Random N = new Random();
        int guess=0;
        int secret = N.nextInt(100)+1;
        String ans = "";

        System.out.println("===============================");
        System.out.println("Guess the Secret Number Game");
        System.out.println("===============================");

        do{
            guess = 0; secret = N.nextInt(101);
            do{
                System.out.print("Enter your guess (1-100): ");
                guess = pen.nextInt();

                if(guess < secret)
                    System.out.println("Too low!");
                else if (guess > secret)
                    System.out.println("Too high!");
                else
                    System.out.println("Congratulations! You guessed the seceret number!");

            }while (guess != secret);

            System.out.print("Play Again (Y/N)?: ");
            ans = pen.next();
        }while (!ans.equalsIgnoreCase("N"));
        System.out.println("Game Ended. Good Bye!");
    }
}