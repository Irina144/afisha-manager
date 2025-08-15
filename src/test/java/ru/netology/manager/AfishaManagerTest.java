package ru.netology.manager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AfishaManagerTest {

    @Test
    void shouldBeEmptyInitially() {
        AfishaManager manager = new AfishaManager();
        assertArrayEquals(new String[]{}, manager.findAll());
    }

    @Test
    void shouldAddAndReturnAll() {
        AfishaManager manager = new AfishaManager();
        manager.add("A");
        manager.add("B");
        assertArrayEquals(new String[]{"A", "B"}, manager.findAll());
    }

    @Test
    void shouldReturnLastWithinLimit() {
        AfishaManager manager = new AfishaManager();
        manager.add("A");
        manager.add("B");
        manager.add("C");
        assertArrayEquals(new String[]{"C", "B", "A"}, manager.findLast());
    }

    @Test
    void shouldRespectCustomLimit() {
        AfishaManager manager = new AfishaManager(2);
        manager.add("A");
        manager.add("B");
        manager.add("C");
        assertArrayEquals(new String[]{"C", "B"}, manager.findLast());
    }
}