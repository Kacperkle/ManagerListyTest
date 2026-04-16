package com.aplikacja;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManagerListyTest {

    private ManagerListy manager;

    @BeforeEach
    void setUp() {
        manager = new ManagerListy();
    }

    @Test
    void testDodajElementPoprawnie() {
        // Act
        manager.dodajElement("A");
        manager.dodajElement("B");
        manager.dodajElement("C");

        assertEquals(3, manager.pobierzRozmiar(),
                "Po dodaniu 3 elementów rozmiar powinien wynosić 3");
    }

    @Test
    void testPustaListaNaPoczatku() {
        assertEquals(0, manager.pobierzRozmiar(),
                "Na początku lista powinna być pusta");
    }
}