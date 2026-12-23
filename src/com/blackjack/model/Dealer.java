package com.blackjack.model;

public class Dealer {
    private final Hand hand=new Hand();

    public Hand getHand() {
        return hand;
    }

    public boolean shouldHit(){
        return hand.getValue()<17;
    }

    public void clearRound(){
        hand.clear();
    }
}
