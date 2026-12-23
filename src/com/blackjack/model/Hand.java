package com.blackjack.model;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> cards=new ArrayList<>();
    public void add(Card card){
        cards.add(card);
    }

    public List<Card> getCards(){
        return cards;
    }

    public int  getValue(){
        int total=0;
        int aceCount=0;
        for(Card card:cards){
            total+=card.getPoints();
        if(card.isAce()){
            aceCount++;
        }
        }
        while (total>21&&aceCount>0){
            total-=10;
            aceCount--;
        }
        return total;
    }
    public boolean isBust(){
        return getValue()>21;
    }

    public void clear(){
        cards.clear();
    }

}
