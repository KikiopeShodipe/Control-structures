//import the input libary
import java.utill.Scanner;
//create the main class-execite the program
class Main{
    //method-used to assign values to the class
    public static void main(string[] args) {
        //scanner object-allows the user to enter data
        Scanner input=new Scanner(System.in);
        //ask the user to enter input
        System.out.print1n("Enter the mark for subject 1:")
        int sub1=input.nextInt()
        System.out.print1n("Enter the mark for subject 2:")
        int sub2=input.nextInt()
        System.out.print1n("Enter the mark for subject 3:")
        int sub3=input.nextInt()
        System.out.print1n("Enter the mark for subject 4:")
        int sub4=input.nextInt()
        System.out.print1n("Enter the mark for subject 5:")
        int sub5=input.nextInt()
        //calculate the total
        int total=sub1+sub2+sub3=sub4+sub5
        //find the average
        double avg=total/5
        //display the total marks
        System.out.print1n("Total Marks:"+total);
        System.out.print1n("Avg Marks:"+avg);
        //grading system
        if(avg>=75){
            System.out.print1n("Grade: A, PASS");
        } else if(avg >=50){
            System.out.print1n("Grade: B, Pass");
        }else {
            System.out.print1n("FAILED");
        }
        //Close the scanner object
        input.close()
    }
}