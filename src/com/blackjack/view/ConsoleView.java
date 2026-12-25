package com.blackjack.view;

import com.blackjack.model.Card;
import com.blackjack.model.Hand;
import com.blackjack.model.Player;

public class ConsoleView {
    // 打印一行
    public void line(String text) {
    System.out.println(text);
    }

   // 庄家
   public void showDealer(Hand hand, boolean hideSecond){
        StringBuilder builder=new StringBuilder("庄家：");
        for(int i=0;i<hand.getCards().size();i++){
            if(i==1&&hideSecond){
                builder.append("[暗牌] ");
            }else {
                builder.append(hand.getCards().get(i)).append(" ");
            }
        }
        if(!hideSecond){
            builder.append("(").append(hand.getValue()).append(" 点)");
        }
        line(builder.toString());
   }

    // 玩家
    public void showPlayer(Player player) {
        StringBuilder builder = new StringBuilder(player.getName() + "：");
        for (Card card : player.getHand().getCards()) {
            builder.append(card).append(" ");
        }
        builder.append("(").append(player.getHand().getValue()).append(" 点)");
        builder.append("  筹码：").append(player.getChips());
        line(builder.toString());
    }

}
