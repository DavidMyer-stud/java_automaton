package com.example.automaton;

public final class TestAutomaton {

    private TestAutomaton() {
    }

    public static State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input must not be null");
        }
        State state = State.S;
        for (char symbol : input.toCharArray()) {
            state = next(state, symbol);
        }
        return state;
    }

    static State next(State state, char symbol) {
        return switch (state) {
            case S -> restart(symbol);
            case ONE -> symbol == 'E' ? State.TWO : restart(symbol);
            case TWO -> symbol == 'S' ? State.THREE : restart(symbol);
            case THREE -> symbol == 'T' ? State.F : restart(symbol);
            case F -> State.F;
        };
    }

    private static State restart(char symbol) {
        return symbol == 'T' ? State.ONE : State.S;
    }
}
