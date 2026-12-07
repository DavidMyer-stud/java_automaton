package com.example.automaton;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TestAutomatonTest {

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
            "'TE ST', ONE",
            "TESS, S",
            "TEXT, ONE"
    })
    void shouldReturnExpectedFinalState(String input, State expected) {
        assertEquals(expected, TestAutomaton.run(input));
    }

    @ParameterizedTest(name = "\"{0}\" contains TEST -> F")
    @ValueSource(strings = {
            "TTEST",
            "TTTEST",
            "TETEST",
            "TTETEST",
            "abcTTESTabc",
            "abcTETESTabc",
            "TETTEST",
            "TESTEST"
    })
    void shouldFindWordWhenMismatchedSymbolIsT(String input) {
        assertEquals(State.F, TestAutomaton.run(input));
    }

    @ParameterizedTest(name = "{0} --{1}--> {2}")
    @CsvSource({
            "S, T, ONE",
            "S, a, S",
            "ONE, E, TWO",
            "ONE, T, ONE",
            "ONE, a, S",
            "TWO, S, THREE",
            "TWO, T, ONE",
            "TWO, a, S",
            "THREE, T, F",
            "THREE, a, S",
            "THREE, S, S",
            "F, T, F",
            "F, a, F"
    })
    void shouldFollowTransitionTable(State from, char symbol, State expected) {
        assertEquals(expected, TestAutomaton.next(from, symbol));
    }

    @Test
    void shouldRejectNullInput() {
        assertThrows(IllegalArgumentException.class, () -> TestAutomaton.run(null));
    }
}
