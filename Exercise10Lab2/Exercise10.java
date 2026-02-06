import java.util.Scanner;

public class Exercise10
{
    public static void main(String[] args)
    {
        double test1, test2, test3;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter test score #1: ");
        test1 = keyboard.nextDouble();

        System.out.print("Enter test score #2: ");
        test2 = keyboard.nextDouble();

        System.out.print("Enter test score #3: ");
        test3 = keyboard.nextDouble();

        TestScores scores = new TestScores();
        scores.setScore1(test1);
        scores.setScore2(test2);
        scores.setScore3(test3);

        System.out.printf(
            "The average test score is %.2f\n",
            scores.getAverageScore()
        );
    }
}
