package rs.raf.mstojanovic5623m.pp.autolang.command.finalcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class CreateAcceptingStateCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"create", "accepting", "state"};
    }
}
