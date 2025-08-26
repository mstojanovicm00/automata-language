package rs.raf.mstojanovic5623m.pp.autolang.command.leadcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class CreateStartAcceptingStateCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"create", "start", "accepting", "state"};
    }
}
