package org.Session9;

import java.util.HashMap;
import java.util.Map;

public class Apple {
    public String color;
    public String model;
    public Map<String, String> contacts = new HashMap<>();

    public String phoneByName(String name) {
        return contacts.get(name);
    }

    public String nameByPhone(String phoneNumber) {
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            if (entry.getValue().equals(phoneNumber)) {
                return entry.getKey();
            }
        }
        return null; }
}