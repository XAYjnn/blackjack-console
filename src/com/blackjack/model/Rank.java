package com.blackjack.model;


//点数
    public enum Rank {
        TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8),
        NINE(9), TEN(10), JACK(10), QUEEN(10), KING(10), ACE(11);


        private final int points;

        Rank(int points) {
            this.points = points;
        }

        public int getPoints() {
            return points;
        }


        public boolean isAce(){
            return this==ACE;
        }


        @Override

        public String toString() {
           if(this==ACE){
               return "A";
           }else if(this==JACK){
               return "J";
           }else if(this==QUEEN){
               return "Q";
           }else if(this==KING){
               return "K";
           }

           return String.valueOf(points);

        }
    }

