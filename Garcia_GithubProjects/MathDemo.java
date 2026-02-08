import java.util.Scanner;
class MathDemo{
    public static void main(String Tin[]) {
        Scanner pen = new Scanner(System.in);
        int n1, n2, x=0;

        System.out.println("Enter two integers");
        System.out.print("First Number: ");
        n1 = pen.nextInt();
        System.out.print("Second Number: ");
        n2 = pen.nextInt();
        System.out.println("Choose Operation:\n[1]Addition\n[2]Subtraction\n[3]Multiplication\n[4]Division");
        int choice = pen.nextInt();

        switch (choice){
            case 1: x = n1 + n2;
            System.out.println("The sum is " + x);
            break;
            case 2: x = n1 - n2;
            System.out.println("The difference is " + x);
            break;
            case 3: x = n1 * n2;
            System.out.println("The product is " + x);
            break;
            case 4: x = n1 / n2;
            System.out.println("The quotient is " + x);
            break;
            default: System.out.println("Invalid Choice.");
        }
    }
}