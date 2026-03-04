/*
* File: Toga.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
* Refatorated: Pók László, Szoft II/N,2026.03.04
*/

package com.example;

import java.util.Scanner;

public class RealEstateRequest {

    public void fillRequest() {
        try (Scanner scn = new Scanner(System.in)) {
            RealEstate realEstate = fillRealEstateObject(scn);
            String output = buildStringFromRealEstateObject(realEstate);
            outputString(output);
            WritingRealEstateToFile.write(output);
        }
    }

    private RealEstate fillRealEstateObject(Scanner scn) {
        RealEstate realestate = new RealEstate();
        realestate.city = inputString("Ingatlan települése: ", scn);
        realestate.address = inputString("Ingatlan címe: ", scn);
        realestate.zip_code = Integer.parseInt(inputString("Ingatlan irányítószáma: ", scn));
        return realestate;
    }

    private String inputString(String messageString, Scanner scn) {
        System.out.print(messageString);
        String data = scn.nextLine();
        return data;
    }

    private void outputString(String string) {
        System.out.println(string);
    }

    private String buildStringFromRealEstateObject(RealEstate realEstate) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(realEstate.city+" ");
        stringBuilder.append(realEstate.address+" ");
        stringBuilder.append(realEstate.zip_code+"\n");
        return stringBuilder.toString();
    }
}
