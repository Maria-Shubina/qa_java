package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    private static final String EXPECTED_EXCEPTION = "Используйте допустимые значения пола животного - самей или самка";
    private static final String UNSUPPORTED_SEX = "Unsupported";
    private static final String MALE = "Самец";
    private static final String FEMALE = "Самка";
    private static final int ONE_KITTENS = 1;

    private Lion lion;

    @Mock
    private Feline feline;

    @Before
    public void setUp() throws Exception {
        lion = new Lion(MALE, feline);
    }

    @Test
    public void testGetKittens() {
        when(feline.getKittens()).thenReturn(ONE_KITTENS);
        int kittens = lion.getKittens();
        assertEquals(ONE_KITTENS, kittens);
    }

    @Test
    public void testDoesHaveManeThrowException() {
        Throwable throwable = catchThrowable(() -> {
            lion = new Lion(UNSUPPORTED_SEX, feline);;
        });
        assertThat(throwable)
                .isInstanceOf(Exception.class)
                .hasMessage(EXPECTED_EXCEPTION);
    }

    @Test
    public void testDoesHaveManeIsTrue() {
       boolean haveMane = lion.doesHaveMane();
       assertTrue(haveMane);
    }

    @Test
    public void testDoesHaveManeIsFalse() throws Exception {
        lion = new Lion(FEMALE, feline);
        boolean haveMane = lion.doesHaveMane();
        assertFalse(haveMane);

    }

    @Test
    public void testGetFood() throws Exception {
        lion.getFood();
        verify(feline, times(1)).getFood(anyString());
    }
}