package com.example;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class FelineTest extends TestCase {

    private static final List<String> EXPECTED_FOOD = List.of("Животные", "Птицы", "Рыба");
    private static final String EXPECTED_FAMILY = "Кошачьи";
    private static final int ONE_KITTENS = 1;
    private static final int TWO_KITTENS = 2;

    private Feline feline;

    @Before
    public void setUp() {
        feline = new Feline();
    }

    @Test
    public void testEatMeat() throws Exception {
        List<String> food = feline.eatMeat();
        assertEquals(EXPECTED_FOOD, food);
    }

    @Test
    public void testGetFamily() {
        String family = feline.getFamily();
        assertEquals(EXPECTED_FAMILY, family);
    }

    @Test
    public void testGetKittensWithoutParameter() {
       int kittens = feline.getKittens();
       assertEquals(ONE_KITTENS, kittens);
    }

    @Test
    public void testTestGetKittensWithParameter() {
       int kittens = feline.getKittens(TWO_KITTENS);
       assertEquals(TWO_KITTENS, kittens);
    }
}