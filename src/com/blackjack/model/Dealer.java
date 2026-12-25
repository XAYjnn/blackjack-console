package com.blackjack.model;
//庄家
public class Dealer {
    private final Hand hand=new Hand();

    // 取手牌
    public Hand getHand() {
        return hand;
    }

    // 要牌
    public boolean shouldHit(){
        return hand.getValue()<17;
    }

    // 清空
    public void clearRound(){
        hand.clear();
    }
}
