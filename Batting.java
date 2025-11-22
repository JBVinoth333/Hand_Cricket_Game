import java.util.Scanner;

class Batting {
    Player player;
    int totalRunPlayer;
    Scanner input = new Scanner(System.in);
    Batting(Player p) {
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
                System.out.println("You: " + run + " Bot: " + botRun + "   |  Your total run: " + totalRunPlayer);
                System.out.println("=======================================================");
                System.out.println("===================You are out!==========================");
                System.out.println("========================================================");
                player.playerScore += totalRunPlayer;
                flag = false;
            } else {
                totalRunPlayer += run;
                System.out.println("You: " + run + " Bot: " + botRun + "   |  Your total run:" + totalRunPlayer);
                System.out.println("You scored " + run + ".");

                if (player.games == 2 && player.botScore < totalRunPlayer) {
                    player.playerScore += totalRunPlayer;
                    System.out.println("Congratulations you are win!!!");
                    player.games++;
                    flag = false;
                }
            }

        }

    }

}