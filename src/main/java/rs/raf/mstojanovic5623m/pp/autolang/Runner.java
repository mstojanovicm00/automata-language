package rs.raf.mstojanovic5623m.pp.autolang;

import rs.raf.mstojanovic5623m.pp.pda.PushdownAutomaton;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public interface Runner {

    Interpreter interpreter = new Interpreter() {};
    RunningWrapper wrapper = new RunningWrapper();

    default PushdownAutomaton execute(String filepath) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filepath));
            Optional<PushdownAutomaton> optional = interpreter.execute(lines);
            if (optional.isPresent()) {
                wrapper.automaton = optional.get();
                return wrapper.automaton;
            }
            return null;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    default boolean evaluate(String input) {
        if (wrapper.automaton != null)
            return this.evaluate(wrapper.automaton, input);
        throw new IllegalStateException("Automaton is null");
    }

    private boolean evaluate(PushdownAutomaton automaton, String input) {
        return automaton.run(input.chars()
                .mapToObj(i -> "'" + (char) i + "'")
                .collect(Collectors.toList()));
    }

    class RunningWrapper {
        PushdownAutomaton automaton;
    }
}
