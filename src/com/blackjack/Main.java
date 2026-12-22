package com.blackjack;

import com.blackjack.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("21点程序启动");
        Deck deck=new Deck();
        deck.shuffle();
        System.out.println(deck.size());
        Card first=deck.draw();
        System.out.println(first);

        Hand hand = new Hand();
        hand.add(new Card(Suit.SPADE, Rank.ACE));
        hand.add(new Card(Suit.HEART, Rank.KING));
        System.out.println(hand.getValue());



    }

}
