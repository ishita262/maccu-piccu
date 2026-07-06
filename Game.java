package isc;

@SuppressWarnings("unused")
public class Game implements DiceGame {
    private boolean base;
    private boolean middle;
    private boolean top;
    private final Menu menu;

    public Game() {
        this.menu = new Menu();
        resetFlags();
    }

    public Game(Menu menu) {
        this.menu = menu;
        resetFlags();
    }

    public void resetFlags() {
        this.base = false;
        this.middle = false;
        this.top = false;
    }

    // TODO (students):
    // 1) Build complete match flow.
    // 2) Validate inputs.
    // 3) Reset the right state at the right time.
    // 4) Use determineWinnerTurn and determineWinnerMatch at the correct points.
    @Override
    public void playGame(String playerName, int numTurns) {
        if (numTurns <= 0) {
            throw new IllegalArgumentException("numTurns must be positive");
        }

        Player human = new HumanPlayer(playerName);
        Player computer = new ComputerPlayer("Computer");

        for (int turn = 0; turn < numTurns; turn++) {
            System.out.println("Turn " + (turn + 1) + ": ");
            resetFlags();
            human.resetTurnScore();
            computer.resetTurnScore();
            System.out.println(human.getName() + "'s Turn: ");
            human.takeTurn(this);
            System.out.println(computer.getName() + "'s Turn: ");
            computer.takeTurn(this);
            determineWinnerTurn(human, computer);
            human.setMatchScore();
            computer.setMatchScore();
            menu.continueGame();
        }

        System.out.println("Final Scores: ");
        determineWinnerMatch(human, computer);

        if(menu.askToPlayAgain()){
            human.resetMatchScore();
            computer.resetMatchScore();

            playGame(playerName, numTurns);
        }

        else{
            return;
        }
    }

    @Override
    public void playTurn(Player player) {

        resetFlags();
        player.resetTurnScore();
        int score = 0;
        boolean scoringActive = false;  

        for (int rollNumber = 1; rollNumber <= 5; rollNumber++) {

            int[] dice = Dice.rollDice(5);

            System.out.println("Dice " + rollNumber + ": ");
            for (int d : dice) {
                System.out.print(d + " ");
            }

            if (!top) {

                for (int i = 0; i < dice.length; i++) {
                    int value = dice[i];

                    if (!base && value == 6) {
                        base = true;
                        System.out.println("(Base)");
                    }

                    else if (base && !middle && value == 3) {
                        middle = true;
                        System.out.println("(Middle)");
                    }

                    else if (middle && !top && value == 1) {
                        top = true;
                        scoringActive = true;
                        System.out.println("(Top)");

                        for (int j = i + 1; j < dice.length; j++) {
                            score += dice[j];
                        }

                        break;
                    }
                }

            } 
            
            else {
                for (int value : dice) {
                    score += value;
                }
            }
        }

        if (!top) {
            score = 0;
        }

        player.setTurnScore(score);
    }


    private void determineWinner(Player player1, int score1, Player player2, int score2) {
        if (score1 > score2) {
            System.out.println(player1.getName() + " wins with a score of " + score1 + " against " + player2.getName() + "'s score of " + score2);
        } else if (score2 > score1) {
            System.out.println(player2.getName() + " wins with a score of " + score2 + " against " + player1.getName() + "'s score of " + score1);
        } else {
            System.out.println("It's a tie!");
        }
    }

    // TODO (students):
    // Extend this if your paper instructions require extra turn-level side effects.
    @Override
    public void determineWinnerTurn(Player player1, Player player2) {
        determineWinner(player1, player1.getTurnScore(), player2, player2.getTurnScore());
    }

    // TODO (students):
    // Extend this if your paper instructions require extra match-level side effects.
    @Override
    public void determineWinnerMatch(Player player1, Player player2) {
        determineWinner(player1, player1.getMatchScore(), player2, player2.getMatchScore());
    }
}
