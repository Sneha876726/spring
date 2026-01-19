package com.core;

public class MasterCard implements Card {

    @Override
    public boolean verify(String CardNo) {
        System.out.println("verification successful for card: " + CardNo);
        return true;
    }

    @Override
    public String toString() {
        return "MasterCard{}";
    }
}
