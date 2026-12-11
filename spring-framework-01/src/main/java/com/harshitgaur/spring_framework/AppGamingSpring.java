package com.harshitgaur.spring_framework;

import com.harshitgaur.spring_framework.game.GameRunner;
import com.harshitgaur.spring_framework.game.GamingConsole;
import com.harshitgaur.spring_framework.game.PacmanGame;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppGamingSpring {
    public static void main(String[] args) {

        try(var context = new AnnotationConfigApplicationContext(GamingConfiguration.class)) {
            context.getBean(GamingConsole.class).up();
            context.getBean(GameRunner.class).run();
        }
    }
}
