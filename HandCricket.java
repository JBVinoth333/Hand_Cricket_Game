import java.util.Scanner;







public class HandCricket{
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        System.out.println("============================================================"+
                           "\n= = = = = = = Welcome to ZS Hand Cricket game = = = = = = \n"+
                           "=============================================================");
        System.out.print("Enter your name: ");
        String playerName=input.next() ;
        System.out.print("Enter your Year of birth: ");
        boolean inputFlag = true;
        int dateOfBirth=0;
        while (inputFlag) {
           if (input.hasNextInt()) {
              dateOfBirth = input.nextInt();
              inputFlag = false;
           } else {
              System.out.println("Invalid input!");
              input.nextLine();
           }
        }
        Player p1=new Player(playerName,dateOfBirth);
        System.out.println("Toss time: \n1.Head\n2.Tail\nChoose Head or Tail ...");
        byte userChoice=input.nextByte();
        byte toss=(byte) (Math.floor(Math.random()*2)+1);
        
        if(userChoice==toss){
            p1.isTossWin=true;
        }else{
            p1.isTossWin=false;
        }
        Game game1=new Game(p1);
        game1.startGame();
        System.out.println(p1.calCulateResult());
        
    }
}