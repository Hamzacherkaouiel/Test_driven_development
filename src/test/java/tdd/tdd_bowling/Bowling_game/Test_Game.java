package tdd.tdd_bowling.Bowling_game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tdd.tdd_bowling.Bowling_Game.Game;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test_Game {
    private Game gamebowling;
    @BeforeEach
    void setup(){
        gamebowling=new Game();
    }

    private void  roll(int times,int pins){
        for (int i=0;i<times;i++){
            gamebowling.roll(pins);
        }
    }


    @Test
     void canScoreGameOfGutters(){
       roll(20,0);
       assertEquals(gamebowling.score(),0);
    }

    @Test
    void canScoreGameOfOnes(){
        roll(20,1);
        assertEquals(gamebowling.score(),20);
    }
    @Test
    void canScoreSpareFollowedByThree(){
        gamebowling.roll(5);
        gamebowling.roll(5);
        gamebowling.roll(3);
        roll(17,0);
        assertEquals(gamebowling.score(),16);
    }

    @Test
    void canScoreStrikeFollowedByThreeAndThree(){
        gamebowling.roll(10);
        gamebowling.roll(3);
        gamebowling.roll(3);
        roll(16,0);
        assertEquals(gamebowling.score(),22);
    }
    @Test
    void perfectGame(){
        roll(20,10);
        assertEquals(gamebowling.score(),300);
    }
}
