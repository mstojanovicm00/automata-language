package rs.raf.mstojanovic5623m.pp.autolang.command.statecreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.CommandInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;
import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CreateStateInterpreter implements CommandInterpreter {

    private final List<CommandTokenizer.Token> states = new ArrayList<>() {
        @Override
        public boolean add(CommandTokenizer.Token token) {
            if (token.getType() != CommandTokenizer.TokenType.IDENTIFIER)
                return false;
            return super.add(token);
        }
    };

    private final CreateStateTokenizer tokenizer = new CreateStateTokenizer();

    @Override
    public CommandTokenizer tokenizer() {
        return this.tokenizer;
    }

    @Override
    public Optional<PushdownAutomatonBuilder> execute(
            PushdownAutomatonBuilder pushdownAutomatonBuilder,
            List<CommandTokenizer.Token> tokens) {
        CommandTokenizer.Token token = tokens.get(2);
        if (this.states.contains(token))
            return Optional.empty();
        this.states.add(token);
        pushdownAutomatonBuilder.addState(token.getWord());
        return Optional.of(pushdownAutomatonBuilder);
    }

    public List<CommandTokenizer.Token> getStates() {
        return states;
    }
}
