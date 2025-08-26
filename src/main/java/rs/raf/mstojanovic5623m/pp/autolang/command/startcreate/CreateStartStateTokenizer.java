package rs.raf.mstojanovic5623m.pp.autolang.command.startcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;
import rs.raf.mstojanovic5623m.pp.autolang.command.CommandTokenizer;

public class CreateStartStateTokenizer implements CommandTokenizer {

    private final CreateStartStateCommand command = new CreateStartStateCommand();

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
