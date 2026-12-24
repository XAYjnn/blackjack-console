package com.blackjack;

import com.blackjack.model.*;
import com.blackjack.service.Game;
import com.blackjack.util.InputUtil;
import com.blackjack.view.ConsoleView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            InputUtil input = new InputUtil(scanner);
            ConsoleView view = new ConsoleView();
            Game game = new Game(input, view);
            game.start();




    }

}
