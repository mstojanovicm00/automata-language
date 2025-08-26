package rs.raf.mstojanovic5623m.pp.autolang.command;

import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;

import java.util.List;
import java.util.Optional;

public interface CommandInterpreter {
    CommandTokenizer tokenizer();
    Optional<PushdownAutomatonBuilder> execute(
            PushdownAutomatonBuilder pushdownAutomatonBuilder,
            List<CommandTokenizer.Token> tokens);

    default Optional<PushdownAutomatonBuilder> interpret(
            PushdownAutomatonBuilder pushdownAutomatonBuilder, String command) {
        List<CommandTokenizer.Token> tokens = this.tokenizer().lex(command);
        if (tokens == null || tokens.isEmpty())
            return null;
        return this.execute(pushdownAutomatonBuilder, tokens);
    }
}
