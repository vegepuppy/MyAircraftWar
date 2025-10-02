package edu.hitsz.aircraft;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;


class HeroAircraftTest {
    private static HeroAircraft heroAircraft;
    @BeforeAll
    static void beforeAll() {
        System.out.println("**--- Executed before all test method in this class ---**");
        heroAircraft = HeroAircraft.getInstance();
    }

    @DisplayName("Test decreaseHP method")
    @Test
    void decreaseHp() {
        System.out.println("**--- Test decreaseHP method test ---**");
        heroAircraft.decreaseHp(30);
        assertEquals(70, heroAircraft.getHp());
        heroAircraft.decreaseHp(-20);
        assertEquals(90, heroAircraft.getHp());
        heroAircraft.decreaseHp(-20);
        assertEquals(100, heroAircraft.getHp());
    }

    @DisplayName("Test setLocation method")
    @Test
    void setLocation() {
        System.out.println("**--- Test setLocation method test ---**");
        heroAircraft.setLocation(0, 10);
        assertEquals(0,heroAircraft.getLocationX());
        assertEquals(10,heroAircraft.getLocationY());
    }

    @Test
    void vanish() {
        System.out.println("**--- Test vanish method test ---**");
        heroAircraft.vanish();
        assertTrue(heroAircraft.notValid());
    }
}