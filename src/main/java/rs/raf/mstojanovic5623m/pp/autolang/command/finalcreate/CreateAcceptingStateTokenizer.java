package rs.raf.mstojanovic5623m.pp.autolang.command.finalcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class CreateAcceptingStateTokenizer implements CommandTokenizer {

    private final CreateAcceptingStateCommand command = new CreateAcceptingStateCommand();

    @Override
    public Command command() {
        return this.command;
    }

    @Override
    public TokenType[] commandTokenTypes() {
        return new TokenType[] {
                TokenType.KEYWORD,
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
