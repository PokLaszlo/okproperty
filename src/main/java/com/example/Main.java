/*
* File: Main.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
* Refatorated: Pók László, Szoft II/N,2026.03.04
*/

package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ingatlan tárolása...");
        RealEstateRequest request = new RealEstateRequest();
        request.fillRequest();
    }
}