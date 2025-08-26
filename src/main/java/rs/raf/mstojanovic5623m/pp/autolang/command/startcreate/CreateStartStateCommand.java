package rs.raf.mstojanovic5623m.pp.autolang.command.startcreate;

import rs.raf.mstojanovic5623m.pp.autolang.command.Command;

public class CreateStartStateCommand implements Command {
    @Override
    public String[] firstWords() {
        return new String[] {"create", "start", "state"};
    }
}
