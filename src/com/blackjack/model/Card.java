package com.blackjack.model;

public class Card {
    private final Suit suit;
    private final Rank rank;
//一张牌
    public Card( Suit suit,Rank rank) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    // 分
    public int getPoints(){
        return rank.getPoints();
    }

    @Override
    // 打印
    public String toString() {
        return suit.getSymbol()+rank;
    }

    // 是不是A
    public boolean isAce(){
        return rank.isAce();
    }
}
