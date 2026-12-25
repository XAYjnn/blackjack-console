package com.blackjack.model;

import java.util.ArrayList;
import java.util.List;
//手牌
public class Hand {
    private final List<Card> cards=new ArrayList<>();
    // 加牌
    public void add(Card card){
        cards.add(card);
    }

    // 取手牌
    public List<Card> getCards(){
        return cards;
    }

    // 算点数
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
    // 爆牌
    public boolean isBust(){
        return getValue()>21;
    }

    // 清空
    public void clear(){
        cards.clear();
    }

}
