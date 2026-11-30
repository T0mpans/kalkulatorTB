
package com.example.kalkulator2tb;

import java.util.ArrayList;
import java.util.Random;

public class Losowe {

    public static void losuj(int ile, int a, int b, ArrayList<Integer> arrayList) {

        Random random = new Random();

        for (int i = 0; i < ile; i++) {
            int liczba = random.nextInt(b - a + 1) + a;
            arrayList.add(liczba);
        }
        arrayList.sort(null);
    }
}
