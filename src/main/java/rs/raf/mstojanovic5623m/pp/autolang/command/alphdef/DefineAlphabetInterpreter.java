package rs.raf.mstojanovic5623m.pp.autolang.command.alphdef;

import rs.raf.mstojanovic5623m.pp.autolang.command.CommandInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;
import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DefineAlphabetInterpreter implements CommandInterpreter {

    private static boolean alreadyExecuted = false;

    private final List<CommandTokenizer.Token> alphabet = new ArrayList<>();

    private final DefineAlphabetTokenizer tokenizer = new DefineAlphabetTokenizer();

    @Override
    public CommandTokenizer tokenizer() {
        return this.tokenizer;
    }

    @Override
    public Optional<PushdownAutomatonBuilder> execute(
            PushdownAutomatonBuilder pushdownAutomatonBuilder,
            List<CommandTokenizer.Token> tokens) {
        if (alreadyExecuted)
            return Optional.empty();
        for (int i = 2; i < tokens.size(); i++) {
            CommandTokenizer.Token token = tokens.get(i);
            this.alphabet.add(token);
            pushdownAutomatonBuilder.addToInputAlphabet(token.getWord());
        }
        alreadyExecuted = true;
        return Optional.of(pushdownAutomatonBuilder);
    }

    public List<CommandTokenizer.Token> getAlphabet() {
        return alphabet;
    }
}
