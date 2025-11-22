import java.util.Scanner;

class Bowling {
    Player player;
    int totalRunComputer;
    Scanner input = new Scanner(System.in);

    Bowling(Player p) {
        player = p;
    }

    void start() {
        player.games++;
        boolean flag = true;
        while (flag) {
            System.out.println("=======================================================");
            System.out.print("Enter the any number 1 to 6: ");
            System.out.println("\n=======================================================");
            byte botRun = (byte) (Math.floor(Math.random() * 6) + 1);
            byte run = input.nextByte();
            if (run < 1 || run > 6) {
                System.out.println("Enter the valid input!");
                continue;
            }
            if (run == botRun && player.games <= 2) {
                System.out.println("You: " + run + " Bot: " + botRun + "   |  Bot total score: " + totalRunComputer);
                System.out.println("=======================================================");
                System.out.println("=================Computer is out!==================");
                System.out.println("=======================================================");
                player.botScore += totalRunComputer;
                flag = false;
            } else {
                totalRunComputer += botRun;
                System.out.println("You: " + run + " Bot: " + botRun + "   |  Bot total score: " + totalRunComputer);
                System.out.println("Computer scored " + botRun + ".");

                if (player.games == 2 && player.playerScore < totalRunComputer) {
                    player.botScore += totalRunComputer;
                    System.out.println("You lose.Computer wins!!!");
                    player.games++;
                    flag = false;
                }
            }
        }
    }
}
