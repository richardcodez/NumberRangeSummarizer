package numberrangesrummarizer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class NumberRangerImplementationTest {

    NumberRangerImplementation numberRangerImplementation;

    @BeforeEach
    void setup() {
        numberRangerImplementation = new NumberRangerImplementation();
    }

    // Tests for collect method

    @Test
    void emptyInputCollect() {
        assertTrue(numberRangerImplementation.collect("").isEmpty());
    }

    @Test
    void validInputCollect() {
        assertEquals(Arrays.asList(1, 2, 3, 5, 6, 7, 10), new ArrayList<>(numberRangerImplementation.collect("1,5,2,3,6,7,10")));
    }

    @Test
    void nullInputCollect() {
        assertTrue(numberRangerImplementation.collect(null).isEmpty());
    }

    @Test
    void spacesCollect() {
        assertEquals(Arrays.asList(1,3,4,10), numberRangerImplementation.collect(" 10, 3 , 4 , 1 "));
    }

    @Test
    void duplicatesCollect() {
        assertEquals(Arrays.asList(1,3,5,5,5,7,10), numberRangerImplementation.collect("1,3,5,5,7,10,5"));
    }

    @Test
    void assumptionOnlyNumericInputCollect() {
        // not expecting non-numeric input
        assertThrows(NumberFormatException.class, () -> numberRangerImplementation.collect("1,3,5,b,10,20"));
    }

    // Tests for summarizeCollection method

    @Test
    void emptyListInputSummarize() {
        assertEquals("", numberRangerImplementation.summarizeCollection(Collections.emptyList()));
    }

    @Test
    void nullInputSummarize() {
        assertEquals("", numberRangerImplementation.summarizeCollection(null));
    }

    @Test
    void singleNumberSummarize() {
        assertEquals("4", numberRangerImplementation.summarizeCollection(Collections.singleton(4)));
    }

    @Test
    void sequentialNumbersSummarize() {
        assertEquals("1-3", numberRangerImplementation.summarizeCollection(Arrays.asList(1,2,3)));
    }

    @Test
    void nonSequentialNumbersSummarize() {
        assertEquals("1,3,5,20", numberRangerImplementation.summarizeCollection(Arrays.asList(1,3,5,20)));
    }

    @Test
    void mixedInputTypeSummarize() {
        assertEquals("1-3,5,8-10", numberRangerImplementation.summarizeCollection(Arrays.asList(1,2,3,5,8,9,10)));
    }

    @Test
    void unsortedNumbersSummarize() {
        assertEquals("1,3,8,20", numberRangerImplementation.summarizeCollection(Arrays.asList(20,1,3,8)));
    }
}