package com.example;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class LionAlexTest extends TestCase {

    private final static List<String> EXPECTED_FRIENDS = List.of("Марти", "Глория", "Мелман");
    private static final String EXPECTED_PLACE_OF_LIVING = "Нью-Йоркский зоопарк";
    private static final int EXPECTED_ZERO_KITTENS = 0;

    private LionAlex lionAlex;

    @Mock
    private Feline feline;

    @Before
    public void setUp() throws Exception {
        lionAlex = new LionAlex(feline);
    }

    @Test
    public void testGetFriends() {
        List<String> friends = lionAlex.getFriends();
        assertEquals(EXPECTED_FRIENDS, friends);
    }

    @Test
    public void testGetPlaceOfLiving() {
        String placeOfLiving = lionAlex.getPlaceOfLiving();
        assertEquals(EXPECTED_PLACE_OF_LIVING, placeOfLiving);
    }

    @Test
    public void testGetKittens() {
        int kittens = lionAlex.getKittens();
        assertEquals(EXPECTED_ZERO_KITTENS, kittens);
    }
}