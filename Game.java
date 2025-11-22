import java.util.Scanner;

class Game {
    Player player;
    Scanner input = new Scanner(System.in);

    Game(Player p) {
        player = p;
    }

    void startGame() {
        if (player.isTossWin) {
            System.out.println("Toss winner is you!\n1.Batting\n2.Bowling\nChoose your option: ");
            player.batOrBowl = input.nextByte();
            player.gameStart();
            if (player.currentRole.equals("bat")) {
                new Batting(player).start();
                System.out.println("Now, you are bowling!\n");
                System.out.println("Computer Target: " + (player.playerScore + 1));
                new Bowling(player).start();
            } else if (player.currentRole.equals("bowl")) {
                new Bowling(player).start();
                System.out.println("Now, you are batting!\n");
                System.out.println("Target: " + (player.botScore + 1));
                new Batting(player).start();
            }

        } else {
            System.out.println("Toss winner is computer!");
            byte comOpt = (byte) (Math.floor(Math.random() * 2) + 1);
            if (comOpt == 1) {
                player.batOrBowl = 2;
            } else {
                player.batOrBowl = 1;
            }
            player.gameStart();
            if (player.currentRole.equals("bat")) {
                new Batting(player).start();
                System.out.println("Now, you are bowling!\n");
                System.out.println("Computer Target: " + (player.playerScore + 1));
                new Bowling(player).start();
            } else if (player.currentRole.equals("bowl")) {
                new Bowling(player).start();
                System.out.println("Now, you are batting!\n");
                System.out.println("Target: " + (player.botScore + 1));
                new Batting(player).start();
            }

        }
    }

}
