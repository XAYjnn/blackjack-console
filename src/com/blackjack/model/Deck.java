package com.blackjack.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards=new ArrayList<>();

    public Deck() {
        rebuild();
    }

    private void rebuild() {
        cards.clear();
        for (Suit suit:Suit.values()){
            for (Rank rank:Rank.values()){
                cards.add(new Card(suit,rank));
            }
        }
    }

    public void shuffle(){
        Collections.shuffle(cards);
    }

    public Card draw() {
        if (cards.isEmpty()) {
            rebuild();
            shuffle();
        }
        return cards.remove(cards.size() - 1);

    }

    public int size(){
        return cards.size();
    }



}
