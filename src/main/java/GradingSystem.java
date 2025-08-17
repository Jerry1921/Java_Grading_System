import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Mark = ");
        int testScore = sc.nextInt();
        sc.nextLine();

        char grade;

        if (testScore<100){


            if (testScore>=90){

                grade = 'A';

            } else if (testScore>=80) {

                grade = 'B';

            } else if (testScore>=70) {

                grade = 'C';

            } else if (testScore>=60) {

                grade = 'D';

            } else {

                grade = 'F';

            }

            String result;

            switch (grade){
                case 'A':
                case 'B' :
                    result = ": Well Done";
                break;

                case 'C' :
                case 'D':
                    result = " : Needs Improvement";
                break;

                default: result = ": Failed";
                break;
            }

             System.out.println(""+grade+result);
        }else {

            //This print statement is extra given for the condition of integer 1 to 100
            System.out.println("Invalid input, give a number between 1 and 100");
        }


    }
}
