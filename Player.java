class Player {
    String playerName;
    int playerScore;
    int botScore;
    boolean isTossWin;
    byte batOrBowl;
    String currentRole;
    byte games = 0;
    int dateOfbirth;

    Player(String playerName, int datOfBirth) {
        this.playerName = playerName;
        this.dateOfbirth = dateOfbirth;

    }

    void gameStart() {
        if (isTossWin && batOrBowl == 1) {
            System.out.println("You choosed batting!\nComputer is bowling!");
            currentRole = "bat";
        } else if (isTossWin && batOrBowl == 2) {
            System.out.println("You choosed bowling!\nComputer is batting!");
            currentRole = "bowl";
        } else if (batOrBowl == 1) {
            System.out.println("Computer choosed batting!\nYou are bowling!");
            currentRole = "bowl";
        } else if (batOrBowl == 2) {
            System.out.println("Computer choosed bowling!\nYou are batting!");
            currentRole = "bat";
        }
    }

    String calCulateResult() {
        if (playerScore < botScore) {
            return "Your Score: " + playerScore + "  |  Computer Score: " + botScore
                    + "\nYou lose, Computer is winner!!!!";
        } else if (playerScore > botScore) {
            return "Your Score: " + playerScore + "  |  Computer Score: " + botScore + "\nYou win the Trophy!!!";
        } else if (playerScore == botScore) {
            return "Your Score: " + playerScore + "  |  Computer Score: " + botScore + "\nThis match was Tie!";
        }
        return "";
    }
}