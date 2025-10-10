package ScissorPaperGame;

import java.util.Random;
import java.util.Scanner;

public class game {
    static class Lose {
        static final String RED = "\u001B[31m";
        static final String GREEN = "\u001B[32m";
        static final String YALLOW = "\u001B[33m";
        static final String BOLD = "\u001B[1m";
        static final String RESET = "\u001B[0m";

        private static void lose(int userScore, int compScore, String ChoiceComputer, String choiceUser){
            compScore ++;
            System.out.println(RED +"You Lose "+ RESET);
            System.out.println(YALLOW + "You choose: " + choiceUser);
            System.out.println("Computer Choose: "+ ChoiceComputer + RESET);
            System.out.println(BOLD+ "Score: " +RESET );
            System.out.println("\t Computer: "+ compScore + ". You: "+ userScore);
        };
        private static void win(int userScore,int compScore, String ChoiceComputer, String choiceUser){
            userScore++;
            System.out.println(GREEN +"Congratulation, You Win!" + RESET);
            System.out.println(YALLOW + "You choose: " + choiceUser);
            System.out.println("Computer Choose: "+ ChoiceComputer + RESET);
            System.out.println(BOLD+ "Score: " +RESET  );
            System.out.println("\t Computer: "+ compScore + ". You: "+ userScore);
        }
    }
    public static void main(){
        // Styling:
        final String RED = "\u001B[31m";
        final String GREEN = "\u001B[32m";
        final String BLUE = "\u001B[34m";
        final String YALLOW = "\u001B[33m";
        final String BOLD = "\u001B[1m";
        String h1 = "\033[1m";  // ANSI code for bold
        String reset = "\033[0m"; // Reset style
        final String UNDERLINE = "\u001B[4m";
        final String RESET = "\u001B[0m";

        // DECLARATION:
        Scanner scan = new Scanner(System.in);
        Random random = new Random();
        Lose lose = new Lose();
        char repeat = 'y' ;
        int userScore = 0;
        int compScore = 0;
        int tie= 0;

        System.out.println( BOLD + " - Rock Paper Scissors Game: " + RESET );
        while (repeat == 'y'){
            System.out.println(h1+ "Choose an option: " + "R: Rock\t" +"P: Paper\t"+ "S: Scissor" + RESET);
            System.out.print(UNDERLINE+ "Your choice:" + RESET);
            char choice = Character.toLowerCase(scan.next().charAt(0));
            String choiceUser = Character.toString(choice);
            switch (choice){
                case 'r'-> choiceUser = "Rock";
                case 'p'-> choiceUser= "Paper";
                case 's'-> choiceUser = "Scissor";
            }
            int computerChoiceId = random.nextInt(1,4);
            String ChoiceComputer = Character.toString(computerChoiceId);
            switch (computerChoiceId){
                case 1->  ChoiceComputer = "Rock";
                case 2-> ChoiceComputer = "Paper";
                case 3-> ChoiceComputer = "Scissor";
            }
            if (ChoiceComputer.equals(choiceUser) ){
                tie++;
                System.out.println( YALLOW + "It's a Tie: "+ tie + RESET);
            } else if (choiceUser.equals("Rock")) {
                if (ChoiceComputer.equals("Paper")){

                    // you lose
                    compScore++;
                    Lose.lose(userScore,compScore,ChoiceComputer,choiceUser);
                }
                else if (ChoiceComputer.equals("Scissor")) {
                    //You win
                    userScore++;
                    Lose.win(userScore,compScore,ChoiceComputer,choiceUser);
                }
            } else if (choiceUser.equals("Scissor")) {
                if (ChoiceComputer.equals("Rock")){

                    // you lose
                    compScore++;
                    Lose.lose(userScore,compScore,ChoiceComputer,choiceUser);

                }else if (ChoiceComputer.equals("Paper")){

                    // you win
                    userScore++;
                    Lose.win(userScore,compScore,ChoiceComputer,choiceUser);
                }
            } else if (choiceUser.equals("Paper")) {
                if (ChoiceComputer.equals("Rock")){

                    // you win
                    userScore++;
                    Lose.win(userScore,compScore,ChoiceComputer,choiceUser);


                } else if (ChoiceComputer.equals("Scissor")) {

                    // you lose
                    compScore++;
                    Lose.lose(userScore,compScore,ChoiceComputer,choiceUser);
                }
            }
            System.out.println("--------------------------------");
            System.out.println("Do You Want To Continue? (y/n) ");
            repeat = scan.next().charAt(0);
            repeat = Character.toLowerCase(repeat);
            if (repeat != 'y'){
                if (userScore<compScore){
                    System.out.println(RED +"Sorry, You Lose the game "+ RESET);
                } else if (userScore>compScore) {
                    System.out.println(GREEN +"Congratulation, You are the winner!" + RESET);
                }else {
                    System.out.println("---- no winner - no loser ");
                }
                System.out.println("Final Score: you:" +userScore+" Computer:" + compScore +"Tie:"+tie);
                System.out.println(BOLD + "\t GoodBye, Thank You..");
            }
        }
    }
}
