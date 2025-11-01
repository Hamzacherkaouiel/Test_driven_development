package tdd.tdd_bowling.Bowling_Game;

public class Game {
    // this is added because we can have one or two additional rolls
    private int[] rolls=new int[21];
    private int index_of_roll=0;
    public void roll(int pins) {
        rolls[index_of_roll]=pins;
        index_of_roll++;
    }
    public int score() {
        int score=0;
        int i=0;
        for ( int frame=0 ; frame < 10 ; frame++) {
            if( rolls[i] == 10 ) {
                if(i + 1 < rolls.length){
                    score+=10 + rolls[i + 1]+rolls[i + 2];
                }
                i+=1;
            }
            else if ( rolls[i] + rolls[i + 1] == 10) {
                score += 10 + rolls[i + 2];
                i+=2;
            }
            else {
               score += rolls[i] + rolls[i + 1];
               i+=2;
           }
        }
        return score;
    }
}
