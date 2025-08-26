package rs.raf.mstojanovic5623m.pp.autolang.command;

import rs.raf.mstojanovic5623m.pp.autolang.command.alphdef.DefineAlphabetInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.finalcreate.CreateAcceptingStateInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.leadcreate.CreateStartAcceptingStateInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.stackdef.DefineStackAlphabetInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.startcreate.CreateStartStateInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.statecreate.CreateStateInterpreter;
import rs.raf.mstojanovic5623m.pp.autolang.command.transitdecl.DeclareTransitionInterpreter;

import java.util.List;

public class Commands {

    private static final DefineAlphabetInterpreter DEFINE_ALPHABET_INTERPRETER;
    private static final DefineStackAlphabetInterpreter DEFINE_STACK_ALPHABET_INTERPRETER;
    private static final CreateStateInterpreter CREATE_STATE_INTERPRETER;
    private static final CreateStartStateInterpreter CREATE_START_STATE_INTERPRETER;
    private static final CreateAcceptingStateInterpreter CREATE_ACCEPTING_STATE_INTERPRETER;
    private static final CreateStartAcceptingStateInterpreter CREATE_START_ACCEPTING_STATE_INTERPRETER;
    private static final DeclareTransitionInterpreter DECLARE_TRANSITION_INTERPRETER;

    static {
        DEFINE_ALPHABET_INTERPRETER = new DefineAlphabetInterpreter();
        DEFINE_STACK_ALPHABET_INTERPRETER = new DefineStackAlphabetInterpreter();
        CREATE_STATE_INTERPRETER = new CreateStateInterpreter();
        CREATE_START_STATE_INTERPRETER = new CreateStartStateInterpreter(CREATE_STATE_INTERPRETER);
        CREATE_ACCEPTING_STATE_INTERPRETER = new CreateAcceptingStateInterpreter(CREATE_STATE_INTERPRETER);
        CREATE_START_ACCEPTING_STATE_INTERPRETER = new CreateStartAcceptingStateInterpreter(CREATE_STATE_INTERPRETER);
        DECLARE_TRANSITION_INTERPRETER = new DeclareTransitionInterpreter(DEFINE_ALPHABET_INTERPRETER, DEFINE_STACK_ALPHABET_INTERPRETER, CREATE_STATE_INTERPRETER);
    }

    public static List<CommandInterpreter> availableCommands() {
        return List.of(DEFINE_ALPHABET_INTERPRETER,
                DEFINE_STACK_ALPHABET_INTERPRETER,
                CREATE_STATE_INTERPRETER,
                CREATE_START_STATE_INTERPRETER,
                CREATE_ACCEPTING_STATE_INTERPRETER,
                CREATE_START_ACCEPTING_STATE_INTERPRETER,
                DECLARE_TRANSITION_INTERPRETER);
    }

    private Commands() {

    }
}
