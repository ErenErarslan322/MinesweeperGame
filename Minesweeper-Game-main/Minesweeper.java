import java.util.Random;
import java.util.Scanner;


public class Minesweeper {

    public static void main(String[] args) {
        int[][] array = new int[5][5];
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                array[i][j] = random.nextInt(2);
            }
        }

        boolean[][] guessed = new boolean[5][5];

        System.out.println("Game has 5 rows and 5 columns and there are several bombs hidden");
        System.out.println("for you to imagine it: ");

        for (int i = 0; i <= 4; i++) {
            System.out.println("x x x x x\n");
        }

        System.out.println("\n");
        System.out.println("Your objective is to get reach 18 points, each space without a bomb is worth 3 points");
        System.out.println("Try not to die, good luck!!\n");
        int points = 0;

        Scanner get = new Scanner(System.in);
        while (points < 18) {
            System.out.print("Your current point: " + points + "\n");
            int row = 0, column = 0;
            boolean validInput = false;

            while (!validInput) {
                System.out.println("Please enter the row you want to guess:");
                row = get.nextInt();
                System.out.println("Please enter the column you want to guess:");
                column = get.nextInt();

                if (row < 1 || row > 5 && column < 1 || column > 5) {
                    System.out.println("Invalid input. Please enter a row and column between 1 and 5.");
                } else if (guessed[row - 1][column - 1]) {
                    System.out.println("You've already guessed this position. Please try a different one.");
                } else {
                    validInput = true;
                }
            }
            guessed[row - 1][column - 1] = true;

            int result = array[row - 1][column - 1];

            switch (result) {
                case 1:
                    System.out.println("+3 points");
                    points += 3;
                    break;
                case 0:
                    System.out.println("You hit the bomb! Game over!!\nRun the code to play again!");
                    points = 0;
                    return;
            }
        }

        if (points == 18)
            System.out.println("You Win!!");

        get.close();
    }
}