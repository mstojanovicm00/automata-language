package rs.raf.mstojanovic5623m.pp.autolang.command.transitdecl;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class DeclareTransitionCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"declare", "transition"};
    }
}
