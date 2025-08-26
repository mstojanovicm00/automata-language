package rs.raf.mstojanovic5623m.pp.autolang.command.stackdef;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class DefineStackAlphabetTokenizer implements CommandTokenizer {

    private final DefineStackAlphabetCommand command = new DefineStackAlphabetCommand();

    @Override
    public Command command() {
        return this.command;
    }

    @Override
    public TokenType[] commandTokenTypes() {
        return new TokenType[] {TokenType.KEYWORD,
                                TokenType.KEYWORD,
                                TokenType.KEYWORD,
                                TokenType.STRING};
    }

    @Override
    public boolean lastRepeated() {
        return true;
    }
}
