package com.headfirst.chapter10;

import java.util.ArrayList;

public class TestWrapper {
    public static void main(String[] args) {
        Integer iWrap = 288;
        System.out.println(iWrap.compareTo(200));
        int unWrapper = iWrap;


        int x = 32;
        ArrayList<Integer> list = new ArrayList<>();

        long easierToRead = 1_000_000_000;
    }
}
