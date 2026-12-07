package com.example.automaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SimpleTestAutomatonTest {

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "abcTES, THREE",
            "TEST, F",
            "xTESTx, F",
            "TESTTEST, F",
            "'', S",
            "abc, S",
            "T, ONE",
            "TE, TWO",
            "TES, THREE",
            "abcTE, TWO",
            "test, S",
            "TEsT, ONE",
            "tEST, ONE",
            "'TE ST', ONE"
    })
    void shouldReturnExpectedFinalState(String input, State expected) {
        assertEquals(expected, SimpleTestAutomaton.run(input));
    }

    @ParameterizedTest(name = "bug: \"{0}\" does not reach F")
    @ValueSource(strings = {"TTEST", "TETEST", "abcTTESTabc", "abcTETESTabc"})
    void shouldDemonstrateBugOnRepeatedFirstLetter(String input) {
        assertNotEquals(State.F, SimpleTestAutomaton.run(input));
    }
}
