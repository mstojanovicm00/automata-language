package rs.raf.mstojanovic5623m.pp.autolang;

import rs.raf.mstojanovic5623m.pp.pda.PushdownAutomaton;

import java.util.List;
import java.util.Optional;

public class OldMain {
    public static void main(String[] args) {
        Interpreter interpreter = new Interpreter() {};
        Optional<PushdownAutomaton> automatonOptional = interpreter.execute(List.of(
                "define alphabet 'a' 'b' 'c'",
                "define stack alphabet '1' '2' '3'",
                "create start state q0",
                "create state q1",
                "create accepting state q2",
                "create state q3",
                "create state q4",
                "create accepting state q5",
                "declare transition q0 'a' '' q2 ''"
        ));
        PushdownAutomaton automaton = automatonOptional.orElse(null);
        if (automaton == null) {
            System.out.println("There was a problem with the automaton creation");
            return;
        }
        System.out.println(automaton.run(List.of("'a'")));
    }
}
