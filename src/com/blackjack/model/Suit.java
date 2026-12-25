package com.blackjack.model;
//花色
public enum Suit {
    SPADE("♠"), HEART("♥"), CLUB("♣"), DIAMOND("♦");

    private final String symbol;

    Suit(String symbol) {
        this.symbol = symbol;
    }

    // 符号
    public String getSymbol() {
        return symbol;
    }
}
