package com.blackjack.model;
//玩家
public class Player {
    private final String name;
    private final Hand hand=new Hand();
    private int chips;
    private int bet;

    public Player(String name,int chips){
        this.name=name;
        this.chips=chips;
    }


    public Hand getHand() {
        return hand;
    }


    public String getName() {
        return name;
    }


    public int getBet() {
        return bet;
    }


    public int getChips() {
        return chips;
    }

//下注
    public void placeBet(int amount){
        chips-=amount;
        bet=amount;
    }


    public void win(){
        chips+=bet*2;
    }

    public void push(){
        chips+=bet;
    }

    public void clearRound(){
        hand.clear();
        bet=0;
    }



}
