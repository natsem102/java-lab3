package ru.semenishcheva.phonebook;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> phoneByName = new LinkedHashMap<>();

    public PhoneBook() {
    }

    public String add(String phone, String name) {
        checkPhone(phone);
        checkName(name);
        String cleanPhone = phone.trim();
        String cleanName = name.trim();
        for (Map.Entry<String, String> entry : phoneByName.entrySet()) {
            if (entry.getValue().equals(cleanPhone) && !entry.getKey().equals(cleanName)) {
                throw new IllegalArgumentException(
                        "Телефон " + cleanPhone + " уже принадлежит контакту " + entry.getKey());
            }
        }
        return phoneByName.put(cleanName, cleanPhone);
    }

    public boolean remove(String name) {
        checkName(name);
        return phoneByName.remove(name.trim()) != null;
    }

    public String getPhone(String name) {
        checkName(name);
        return phoneByName.get(name.trim());
    }

    public boolean hasName(String name) {
        return name != null && phoneByName.containsKey(name.trim());
    }

    public boolean hasPhone(String phone) {
        return phone != null && phoneByName.containsValue(phone.trim());
    }

    public int size() {
        return phoneByName.size();
    }

    public String[] pairs() {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, String> entry : phoneByName.entrySet()) {
            result.add(entry.getValue() + " - " + entry.getKey());
        }
        return result.toArray(new String[0]);
    }

    public String[] phones() {
        return phoneByName.values().toArray(new String[0]);
    }

    public String[] names() {
        return phoneByName.keySet().toArray(new String[0]);
    }

    public String[] namesStartingWith(String prefix) {
        if (prefix == null || prefix.isBlank()) {
            throw new IllegalArgumentException("Начало имени не может быть пустым");
        }
        String lower = prefix.trim().toLowerCase();
        List<String> result = new ArrayList<>();
        for (String name : phoneByName.keySet()) {
            if (name.toLowerCase().startsWith(lower)) {
                result.add(name);
            }
        }
        return result.toArray(new String[0]);
    }

    private static void checkPhone(String phone) {
        if (phone == null || !phone.trim().matches("\\+?\\d{5,15}")) {
            throw new IllegalArgumentException("Телефон должен состоять из 5-15 цифр, можно с плюсом в начале");
        }
    }

    private static void checkName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
    }

    @Override
    public String toString() {
        if (phoneByName.isEmpty()) {
            return "Справочник пуст";
        }
        return String.join("\n", pairs());
    }
}
