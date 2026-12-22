package com.blackjack.model;

public class Card {
    private final Suit suit;
    private final Rank rank;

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

    public int getPoints(){
        return rank.getPoints();
    }

    @Override
    public String toString() {
        return suit.getSymbol()+rank;
    }

    public boolean isAce(){
        return rank.isAce();
    }
}
