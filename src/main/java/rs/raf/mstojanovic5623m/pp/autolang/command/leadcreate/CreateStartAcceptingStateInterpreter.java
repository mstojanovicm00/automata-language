package rs.raf.mstojanovic5623m.pp.autolang.command.leadcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.CommandInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;
import rs.raf.mstojanovic5623m.pp.autolang.command.statecreate.CreateStateInterpreter;
import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;

import java.util.List;
import java.util.Optional;

public class CreateStartAcceptingStateInterpreter implements CommandInterpreter {

    private final CreateStateInterpreter createStateInterpreter;

    private final CreateStartAcceptingStateTokenizer tokenizer = new CreateStartAcceptingStateTokenizer();

    public CreateStartAcceptingStateInterpreter(CreateStateInterpreter createStateInterpreter) {
        this.createStateInterpreter = createStateInterpreter;
    }

    @Override
    public CommandTokenizer tokenizer() {
        return this.tokenizer;
    }

    @Override
    public Optional<PushdownAutomatonBuilder> execute(
            PushdownAutomatonBuilder pushdownAutomatonBuilder,
            List<CommandTokenizer.Token> tokens) {
        CommandTokenizer.Token token = tokens.get(3);
        if (this.createStateInterpreter.getStates().contains(token))
            return Optional.empty();
        this.createStateInterpreter.getStates().add(token);
        pushdownAutomatonBuilder.addStartAcceptingState(token.getWord());
        return Optional.of(pushdownAutomatonBuilder);
    }
}
