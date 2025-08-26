package rs.raf.mstojanovic5623m.pp.autolang.command.alphdef;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class DefineAlphabetTokenizer implements CommandTokenizer {

    private final DefineAlphabetCommand command = new DefineAlphabetCommand();

    @Override
    public Command command() {
        return this.command;
    }

    @Override
    public TokenType[] commandTokenTypes() {
        return new TokenType[] {TokenType.KEYWORD,
                                TokenType.KEYWORD,
                                TokenType.STRING};
    }

    @Override
    public boolean lastRepeated() {
        return true;
    }
}
