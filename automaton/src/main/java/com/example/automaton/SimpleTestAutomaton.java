package com.example.automaton;

public final class SimpleTestAutomaton {

    private SimpleTestAutomaton() {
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
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> symbol == 'E' ? State.TWO : State.S;
            case TWO -> symbol == 'S' ? State.THREE : State.S;
            case THREE -> symbol == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }
}
