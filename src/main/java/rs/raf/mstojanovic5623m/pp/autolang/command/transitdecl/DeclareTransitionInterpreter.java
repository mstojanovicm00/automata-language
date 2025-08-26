package rs.raf.mstojanovic5623m.pp.autolang.command.transitdecl;

import rs.raf.mstojanovic5623m.pp.autolang.command.CommandInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;
import rs.raf.mstojanovic5623m.pp.autolang.command.alphdef.DefineAlphabetInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.stackdef.DefineStackAlphabetInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.statecreate.CreateStateInterpreter;
import rs.raf.mstojanovic5623m.pp.pda.builder.PushdownAutomatonBuilder;
import rs.raf.mstojanovic5623m.pp.pda.stack.Z;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DeclareTransitionInterpreter implements CommandInterpreter {

    private final DefineAlphabetInterpreter defineAlphabetInterpreter;
    private final DefineStackAlphabetInterpreter defineStackAlphabetInterpreter;
    private final CreateStateInterpreter createStateInterpreter;

    private final DeclareTransitionTokenizer tokenizer = new DeclareTransitionTokenizer();

    public DeclareTransitionInterpreter(DefineAlphabetInterpreter defineAlphabetInterpreter, DefineStackAlphabetInterpreter defineStackAlphabetInterpreter, CreateStateInterpreter createStateInterpreter) {
        this.defineAlphabetInterpreter = defineAlphabetInterpreter;
        this.defineStackAlphabetInterpreter = defineStackAlphabetInterpreter;
        this.createStateInterpreter = createStateInterpreter;
    }

    private Object changeToZ(String symbol) {
        if (symbol.equals("''"))
            return Z.getZ().getValue();
        return symbol;
    }

    @Override
    public CommandTokenizer tokenizer() {
        return this.tokenizer;
    }

    @Override
    public Optional<PushdownAutomatonBuilder> execute(
            PushdownAutomatonBuilder pushdownAutomatonBuilder,
            List<CommandTokenizer.Token> tokens) {
        CommandTokenizer.Token currState = tokens.get(2);
        CommandTokenizer.Token inputSymbol = tokens.get(3);
        CommandTokenizer.Token stackTopSymbol = tokens.get(4);
        CommandTokenizer.Token nextState = tokens.get(5);
        List<CommandTokenizer.Token> newStackTopSymbols = tokens.subList(6, tokens.size());
        if (!this.defineAlphabetInterpreter.getAlphabet().contains(inputSymbol))
            return Optional.empty();
        if (!this.defineStackAlphabetInterpreter.getAlphabet().contains(stackTopSymbol))
            return Optional.empty();
        for (CommandTokenizer.Token t : newStackTopSymbols) {
            if (!this.defineStackAlphabetInterpreter.getAlphabet().contains(t))
                return Optional.empty();
        }
        if (!this.createStateInterpreter.getStates().contains(currState))
            return Optional.empty();
        if (!this.createStateInterpreter.getStates().contains(nextState))
            return Optional.empty();
        pushdownAutomatonBuilder.addTransition(
                currState.getWord(),
                inputSymbol.getWord(),
                this.changeToZ(stackTopSymbol.getWord()),
                nextState.getWord(),
                newStackTopSymbols.stream()
                        .map(CommandTokenizer.Token::getWord)
                        .map(this::changeToZ)
                        .collect(Collectors.toList()));
        return Optional.of(pushdownAutomatonBuilder);
    }
}
