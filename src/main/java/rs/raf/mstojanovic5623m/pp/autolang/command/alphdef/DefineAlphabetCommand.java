package rs.raf.mstojanovic5623m.pp.autolang.command.alphdef;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class DefineAlphabetCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"define", "alphabet"};
    }
}
