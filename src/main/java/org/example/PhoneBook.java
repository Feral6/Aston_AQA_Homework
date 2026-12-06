package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private Map<String, List<String>> records = new HashMap<>();

    public void add(String lastName, String phone) {
        if (!records.containsKey(lastName)) {
            records.put(lastName, new ArrayList<>());
        }
        records.get(lastName).add(phone);
    }

    public List<String> get(String lastName) {
        if (!records.containsKey(lastName)) {
            return new ArrayList<>();
        }
        return records.get(lastName);
    }
}