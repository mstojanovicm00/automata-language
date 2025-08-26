package rs.raf.mstojanovic5623m.pp.autolang;

import rs.raf.mstojanovic5623m.pp.autolang.command.CommandInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.Commands;
import rs.raf.mstojanovic5623m.pp.pda.PushdownAutomaton;
import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;

import java.util.List;
import java.util.Optional;

public interface Interpreter {
    default Optional<PushdownAutomaton> execute(List<String> input) {
        Optional<PushdownAutomatonBuilder> builder = Optional.of(new PushdownAutomatonBuilder());
        for (String s : input) {
            if (s.isBlank())
                continue;
            CommandInterpreter interpreter = this.pick(s);
            if (interpreter == null)
                return Optional.empty();
            builder = interpreter.interpret(builder.get(), s);
            if (builder.isEmpty())
                return Optional.empty();
        }
        return Optional.of(builder.get().toPushdownAutomaton());
    }

    private CommandInterpreter pick(String input) {
        String[] words = input.split(" ");
        for (CommandInterpreter comm : Commands.availableCommands()) {
            if (comm.tokenizer().command().accept(words))
                return comm;
        }
        return null;
    }
}
