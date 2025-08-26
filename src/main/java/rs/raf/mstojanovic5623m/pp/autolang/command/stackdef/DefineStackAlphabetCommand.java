package rs.raf.mstojanovic5623m.pp.autolang.command.stackdef;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class DefineStackAlphabetCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"define", "stack", "alphabet"};
    }
}
