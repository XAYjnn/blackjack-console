package com.blackjack.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//一副牌
public class Deck {
    private final List<Card> cards=new ArrayList<>();

    public Deck() {
        rebuild();
    }

    // 重建牌堆
    private void rebuild() {
        cards.clear();
        for (Suit suit:Suit.values()){
            for (Rank rank:Rank.values()){
                cards.add(new Card(suit,rank));
            }
        }
    }

    // 洗牌
    public void shuffle(){
        Collections.shuffle(cards);
    }

    // 发牌
    public Card draw() {
        if (cards.isEmpty()) {
            rebuild();
            shuffle();
        }
        return cards.remove(cards.size() - 1);

    }

    // 剩余张数
    public int size(){
        return cards.size();
    }



}
