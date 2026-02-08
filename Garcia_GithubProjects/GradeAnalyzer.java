import java.util.Scanner;
class GradeAnalyzer{
        static Scanner pen = new Scanner(System.in);
    public static void main(String Tin[]) {
        int[] grades = new int[5];
        double sum = 0;

        System.out.println("----- Grade Analyzer -----");
        int highest = 0;
        System.out.println("Enter grades: ");
        for (int i=0; i<grades.length; i++){
            grades[i] = pen.nextInt();
            sum += grades[i];
            if (grades[i] > highest)
                highest = grades[i];
        }
        double ave = sum / grades.length;
        System.out.println("Average Grade: " + ave);
        System.out.println("Highest Grade: " + highest);
    }
}