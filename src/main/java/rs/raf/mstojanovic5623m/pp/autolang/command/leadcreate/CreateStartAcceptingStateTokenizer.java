package rs.raf.mstojanovic5623m.pp.autolang.command.leadcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class CreateStartAcceptingStateTokenizer implements CommandTokenizer {

    private final CreateStartAcceptingStateCommand command = new CreateStartAcceptingStateCommand();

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
                TokenType.KEYWORD,
                TokenType.IDENTIFIER
        };
    }

    @Override
    public boolean lastRepeated() {
        return false;
    }
}
