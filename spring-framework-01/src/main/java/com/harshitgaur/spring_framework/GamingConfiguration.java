package com.harshitgaur.spring_framework;

import com.harshitgaur.spring_framework.game.GameRunner;
import com.harshitgaur.spring_framework.game.GamingConsole;
import com.harshitgaur.spring_framework.game.PacmanGame;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GamingConfiguration {

    @Bean
    public GamingConsole game(){
        var game = new PacmanGame();
        return game;
    }

    @Bean
    public GameRunner gameRunner(GamingConsole game){
        var gameRunner = new GameRunner(game);
        return gameRunner;
    }
        //var game = new MarioGame();
        //var game = new SuperContraGame();
//        var game = new PacmanGame();
//        var gameRunner = new GameRunner(game);
//        gameRunner.run();
}