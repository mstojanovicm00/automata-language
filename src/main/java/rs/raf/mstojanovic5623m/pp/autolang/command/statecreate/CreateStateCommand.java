package rs.raf.mstojanovic5623m.pp.autolang.command.statecreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class CreateStateCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"create", "state"};
    }
}
