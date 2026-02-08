import java.util.Scanner;
class OddEven{
    public static void main(String Tin[]) {
        Scanner pen = new Scanner(System.in);
        int num=0, ctr=0, ectr=0, octr=0;
        int arrN[];

        System.out.print("How many numbers: ");
        ctr = pen.nextInt();

        arrN = new int[ctr];

        int i=1;
        do{
            System.out.print("Enter an Integer No: ");
            num = pen.nextInt();
            arrN[i-1] = num;
            System.out.println("You entered " + chkEO(num)+ " number.");
            ++i;
        }while(i<=ctr);

        for(int x=0; x<arrN.length; ++x){
            if (arrN[x]%2==0)
                ++ectr;
            else
                ++octr;
        }

        System.out.println("Total number of Even numbers: " + ectr);
        System.out.println("Total number of Odd numbers: " + octr);

    /*    for (int i=1; i<=ctr; ++i){
            System.out.print("Enter an Integer No: ");
            num = pen.nextInt();
            System.out.println("You entered " + chkEO(num)+ " number.");
        } */
    }

    static String chkEO(int x){
        if (x%2==0)
            return "Even";
        else
            return "Odd";
    }

    /* static boolean checkEven(int num){
    if(num%2==0)
    return true;
    else
        return false;
    }
    if(checkEven(num))
    System.out.println("The number is even.");
    else
        System.out.println("The number is odd.");
    */
}