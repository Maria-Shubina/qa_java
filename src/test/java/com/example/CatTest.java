package com.example;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class CatTest extends TestCase {

    private static final String EXPECTED_SOUND = "Мяу";

    private Cat cat;

    @Mock
    Feline feline;

    @Before
    public void setUp() throws Exception {
        cat = new Cat(feline);
    }

    @Test
    public void testGetSound() {
        System.out.println(cat);
        String sound = cat.getSound();
        assertEquals(EXPECTED_SOUND, sound);
    }

    @Test
    public void testGetFood() throws Exception {
        cat.getFood();
        verify(feline, times(1)).eatMeat();
    }
}