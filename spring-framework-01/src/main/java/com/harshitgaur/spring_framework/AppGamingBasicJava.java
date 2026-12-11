package com.harshitgaur.spring_framework;

import com.harshitgaur.spring_framework.game.GameRunner;
import com.harshitgaur.spring_framework.game.PacmanGame;

public class AppGamingBasicJava {
    public static void main(String[] args) {
        //var game = new MarioGame();
        //var game = new SuperContraGame();
        var game = new PacmanGame();
        var gameRunner = new GameRunner(game);
        gameRunner.run();
    }
}
