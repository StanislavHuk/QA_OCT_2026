package org.Session8;
import org.Session7.Android;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ListAndroid {
    public static void main (String[] args) {
        List<Android> androidList = new ArrayList<>();
        String[] colors = {"red", "black", "white", "blue", "green", "yellow", "gray", "gold", "pink", null };
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            androidList.add(new Android());
            androidList.get(i).color = colors[random.nextInt(colors.length)];
            androidList.get(i).model = "Samsung 25s";
        }
        for (Android phone : androidList) {
            if(phone.color == null){
                throw new RuntimeException( "Android color is null" );
            }
            System.out.println(phone.color + "---" + phone.model);
        }
    }
}
