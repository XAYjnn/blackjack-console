package com.blackjack.service;
import com.blackjack.model.Dealer;
import com.blackjack.model.Deck;
import com.blackjack.model.Player;
import com.blackjack.util.InputUtil;
import com.blackjack.view.ConsoleView;

public class Game {
    private final Player player;
    private final Dealer dealer;
    private final Deck deck;
    private final InputUtil input;
    private final ConsoleView view;

    public Game(InputUtil input, ConsoleView view) {
        this.dealer = new Dealer();
        this.player = new Player("玩家", 100);
        this.deck = new Deck();
        this.input = input;
        this.view = view;
    }

//开始
    public void start() {
        view.line("=========21点=========");
        view.line("初始筹码：" + player.getChips());

        while (player.getChips() > 0) {
            playRound();
            if (player.getChips() <= 0) {
                view.line("筹码输光了，请重新开局");
                return;
            }

            String again = input.readChoice("再来一局？(y/n) ", "y", "n");
            if ("n".equals(again)) {
                break;
            }
        }
        view.line("游戏结束，剩余筹码：" + player.getChips());
    }



    private void playRound() {
        player.clearRound();
        dealer.clearRound();
        deck.shuffle();
        int bet = input.readInt(  "请下注（1~" + player.getChips() + "）：", 1, player.getChips());
        player.placeBet(bet);

        player.getHand().add(deck.draw());
        dealer.getHand().add(deck.draw());
        player.getHand().add(deck.draw());
        dealer.getHand().add(deck.draw());

        view.showDealer(dealer.getHand(), true);
        view.showPlayer(player);
        playPlayerTurn();

        if (player.getHand().isBust()) {
            view.line("你爆牌了，本局输 " + player.getBet());
            view.line("当前筹码：" + player.getChips());
            return;
        }


        view.showDealer(dealer.getHand(), false);
        playDealerTurn();
        settle();

    }

    // 玩家回合
    private void playPlayerTurn() {
        while (!player.getHand().isBust()) {
            String choice = input.readChoice("要牌(h) / 停牌(s)：", "h", "s");
            if ("s".equals(choice)) {
                return;
            }
            player.getHand().add(deck.draw());
            view.showPlayer(player);
        }
    }


    // 庄家回合
    private void playDealerTurn() {
        while (dealer.shouldHit()) {
            view.line("庄家不足 17 点，继续要牌");
            dealer.getHand().add(deck.draw());
            view.showDealer(dealer.getHand(), false);

        }
    }

    // 结算
    private void settle() {
        int playerPoint = player.getHand().getValue();
        int dealerPoint = dealer.getHand().getValue();

        if (dealer.getHand().isBust()) {
            view.line("庄家爆牌，你赢了 " + player.getBet());
            player.win();
        }else if (playerPoint > dealerPoint) {
            view.line("你赢了 " + player.getBet());
            player.win();
        } else if (playerPoint < dealerPoint) {
            view.line("你输了 " + player.getBet());
        }else {
            view.line("平局，退还筹码");
            player.push();
        }
        view.line("当前筹码：" + player.getChips());

    }
}
