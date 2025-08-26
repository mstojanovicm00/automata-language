package rs.raf.mstojanovic5623m.pp.autolang.command;

public interface Command {
    String[] firstWords();

    default boolean accept(String[] words) {
        String[] firstWords = firstWords();
        if (firstWords.length > words.length)
            return false;
        for (int i = 0; i < firstWords.length; i++) {
            if (!firstWords[i].equals(words[i]))
                return false;
        }
        return true;
    }
}
