import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

//        JAVA DICE ROLLER PROGRAM

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numOfDice;
        int total = 0;

        IO.println("Enter the # of dice to roll: ");
        numOfDice = scanner.nextInt();

        if (numOfDice > 0) {

            for (int i = 0; i < numOfDice; i++) {
                int roll = random.nextInt(1,7);
                printDie(roll);
                IO.println("You rolled " + roll);
                total += roll;
            }
            IO.println("Total: " + total);
        } else {
            IO.println("# of dice must be greater than 0");
        }

        scanner.close();
    }

    static void printDie(int roll) {
        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
                """;
        String dice3 = """
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;
        String dice4 = """
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;
        String dice6 = """
                 -------
                |  ●  ●  |
                |  ●  ●  |
                |  ●  ●  |
                 -------
                """;

        switch (roll) {
            case 1 -> IO.println(dice1);
            case 2 -> IO.println(dice2);
            case 3 -> IO.println(dice3);
            case 4 -> IO.println(dice4);
            case 5 -> IO.println(dice5);
            case 6 -> IO.println(dice6);
            default -> IO.println("Invalid roll");
        }
    }
}
