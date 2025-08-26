package rs.raf.mstojanovic5623m.pp.autolang.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public interface CommandTokenizer {
    Command command();
    TokenType[] commandTokenTypes();
    boolean lastRepeated();

    default List<Token> lex(String command) {
        List<Token> tokens = tokenize(command);
        List<TokenType> tokenTypes = tokens.stream().map(Token::getType).collect(Collectors.toList());
        if (tokenTypes.size() != commandTokenTypes().length && !lastRepeated())
            return null;
        for (int i = 0; i < tokenTypes.size(); i++) {
            TokenType tokenType = tokenTypes.get(i);
            TokenType shouldBe = (i < commandTokenTypes().length) ? commandTokenTypes()[i]
                    : commandTokenTypes()[commandTokenTypes().length - 1];
            if (tokenType != shouldBe)
                return null;
        }
        return tokens;
    }

    private List<Token> tokenize(String command) {
        String[] words = command.split(" ");
        if (!this.command().accept(words))
            return List.of();
        List<Token> tokens = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            TokenType type = null;
            for (TokenType t : TokenType.values()) {
                if (word.matches(t.regex)) {
                    type = t;
                    break;
                }
            }
            if (type == null)
                return List.of();
            Token token = new Token(word, type, i + 1);
            tokens.add(token);
        }
        return tokens;
    }

    class Token {
        private final String word;
        private final TokenType type;
        private final int position;
        public Token(String word, TokenType type, int position) {
            this.word = word;
            this.type = type;
            this.position = position;
        }
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Token token = (Token) o;
            return Objects.equals(word, token.word) && type == token.type;
        }
        @Override
        public int hashCode() {
            return Objects.hash(word, type);
        }
        public String getWord() {
            return word;
        }
        public TokenType getType() {
            return type;
        }
        public int getPosition() {
            return position;
        }
    }

    enum TokenType {
        KEYWORD("define|alphabet|stack|declare|initial|stack|symbol|create|state|start|accepting|transition"),
        STRING("'.*?'"),
        IDENTIFIER("[a-zA-Z_][a-zA-Z_0-9]*");

        private final String regex;

        TokenType(String regex) {
            this.regex = regex;
        }
    }
}
