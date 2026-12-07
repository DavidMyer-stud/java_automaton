package com.example.automaton;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<String> inputs = List.of("abcTESTabc", "abcTES", "TEST", "abc", "TTEST", "TETEST", "abcTTESTabc");
        System.out.printf("%-14s %-8s %-8s%n", "input", "simple", "fixed");
        inputs.forEach(s -> System.out.printf("%-14s %-8s %-8s%n",
                s, SimpleTestAutomaton.run(s), TestAutomaton.run(s)));
    }
}
