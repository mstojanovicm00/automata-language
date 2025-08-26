package rs.raf.mstojanovic5623m.pp.autolang.command.transitdecl;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class DeclareTransitionTokenizer implements CommandTokenizer {

    private final DeclareTransitionCommand command = new DeclareTransitionCommand();

    @Override
    public Command command() {
        return this.command;
    }

    @Override
    public TokenType[] commandTokenTypes() {
        return new TokenType[] {
                TokenType.KEYWORD,
                TokenType.KEYWORD,
                TokenType.IDENTIFIER,
                TokenType.STRING,
                TokenType.STRING,
                TokenType.IDENTIFIER,
                TokenType.STRING
        };
    }

    @Override
    public boolean lastRepeated() {
        return true;
    }
}
