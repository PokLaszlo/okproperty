/*
* File: Fem.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT,
* Refatorated: Pók László, Szoft II/N,2026.03.04
*/

package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;

public class WritingRealEstateToFile {
    public static void write(String data) {
        try {
            try_write(data);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    private static void try_write(String data) throws IOException{
        FileWriter file = new FileWriter("adat.txt", 
            Charset.forName("utf8"), 
            true);          
        file.write(data);            
        file.close();
    }
}
