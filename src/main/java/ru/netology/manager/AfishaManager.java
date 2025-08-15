package ru.netology.manager;

import java.util.Arrays;

public class AfishaManager {
    private String[] items = new String[0]; // храним фильмы
    private final int limit; // лимит для findLast

    public AfishaManager() {
        this(5);
    }

    public AfishaManager(int limit) {
        this.limit = limit;
    }

    public void add(String movie) {
        String[] tmp = new String[items.length + 1];
        System.arraycopy(items, 0, tmp, 0, items.length);
        tmp[tmp.length - 1] = movie;
        items = tmp;
    }

    public String[] findAll() {
        return Arrays.copyOf(items, items.length);
    }

    public String[] findLast() {
        int resultLength = Math.min(items.length, limit);
        String[] result = new String[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = items[items.length - 1 - i];
        }
        return result;
    }
}