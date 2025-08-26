package rs.raf.mstojanovic5623m.pp.autolang.command.statecreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class CreateStateTokenizer implements CommandTokenizer {

    private final CreateStateCommand command = new CreateStateCommand();

    @Override
    public Command command() {
        return this.command;
    }

    @Override
    public TokenType[] commandTokenTypes() {
        return new TokenType[] {
                TokenType.KEYWORD,
                TokenType.KEYWORD,
                TokenType.IDENTIFIER
        };
    }

    @Override
    public boolean lastRepeated() {
        return false;
    }
}
