import java.util.*;

public class SimpleLexer {

    // ===== TOKEN CLASS =====
    static class Token {
        String type;
        String lexeme;
        int line;
        int column;

        Token(String type, String lexeme, int line, int column) {
            this.type = type;
            this.lexeme = lexeme;
            this.line = line;
            this.column = column;
        }

        @Override
        public String toString() {
            return "[" + type + "] " + lexeme +
                   " (line " + line + ", col " + column + ")";
        }
    }

    // ===== KEYWORDS =====
    static Set<String> keywords = new HashSet<>(Arrays.asList(
        "public", "class", "private", "static", "final",
        "void", "int", "double", "String",
        "if", "else", "new", "return"
    ));

    static List<Token> tokens = new ArrayList<>();
    static Map<String, String> symbolTable = new HashMap<>();

    public static void main(String[] args) {

        String input =
            "public class PotionBrewer {\n" +
            " private static final double HERB_PRICE = 5.50;\n" +
            " private static final int MUSHROOM_PRICE = 3;\n" +
            " private String brewerName;\n" +
            " private double goldCoins;\n" +
            " private int potionsBrewed;\n" +
            "\n" +
            " public PotionBrewer(String name, double startingGold) {\n" +
            "  this.brewerName = name;\n" +
            "  this.goldCoins = startingGold;\n" +
            "  this.potionsBrewed = 0;\n" +
            " }\n" +
            "}\n";

        scan(input);
        printTokens();
        printSymbolTable();
    }

    // ===== SCANNER =====
    static void scan(String input) {

        int i = 0;
        int line = 1;
        int column = 1;

        while (i < input.length()) {
            char current = input.charAt(i);

            // Whitespace
            if (current == ' ' || current == '\t') {
                i++;
                column++;
            }
            else if (current == '\n') {
                i++;
                line++;
                column = 1;
            }

            // Identifier or Keyword
            else if (Character.isLetter(current) || current == '_') {
                int start = i;
                int startCol = column;

                while (i < input.length() &&
                      (Character.isLetterOrDigit(input.charAt(i)) || input.charAt(i) == '_')) {
                    i++;
                    column++;
                }

                String lexeme = input.substring(start, i);

                if (keywords.contains(lexeme)) {
                    tokens.add(new Token("KEYWORD", lexeme, line, startCol));
                } else {
                    tokens.add(new Token("IDENTIFIER", lexeme, line, startCol));
                    symbolTable.putIfAbsent(lexeme, "IDENTIFIER");
                }
            }

            // Number
            else if (Character.isDigit(current)) {
                int start = i;
                int startCol = column;

                while (i < input.length() &&
                      (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    i++;
                    column++;
                }

                String number = input.substring(start, i);
                tokens.add(new Token("NUMBER", number, line, startCol));
            }

            // String literal
            else if (current == '"') {
                int startCol = column;
                i++;
                column++;

                int start = i;
                while (i < input.length() && input.charAt(i) != '"') {
                    i++;
                    column++;
                }

                String text = input.substring(start, i);
                i++;
                column++;

                tokens.add(new Token("STRING_LITERAL", text, line, startCol));
            }

            // Comment //
            else if (current == '/' && i + 1 < input.length() && input.charAt(i + 1) == '/') {
                while (i < input.length() && input.charAt(i) != '\n') {
                    i++;
                    column++;
                }
            }

            // Operator / Separator
            else {
                tokens.add(new Token("SYMBOL", String.valueOf(current), line, column));
                i++;
                column++;
            }
        }
    }

    // ===== OUTPUT =====
    static void printTokens() {
        System.out.println("==== TOKENS ====");
        for (Token t : tokens) {
            System.out.println(t);
        }
    }

    static void printSymbolTable() {
        System.out.println("\n==== SYMBOL TABLE ====");
        for (String key : symbolTable.keySet()) {
            System.out.println(key);
        }
    }
}
