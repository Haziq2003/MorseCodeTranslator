package se.tayyab;

import java.util.HashMap;
import java.util.Map;

public class MorseTranslator {

    private static final Map<Character, String> EN_TO_MORSE = new HashMap<>();

    static {
        // Letters A-Z
        EN_TO_MORSE.put('A', ".-");
        EN_TO_MORSE.put('B', "-...");
        EN_TO_MORSE.put('C', "-.-.");
        EN_TO_MORSE.put('D', "-..");
        EN_TO_MORSE.put('E', ".");
        EN_TO_MORSE.put('F', "..-.");
        EN_TO_MORSE.put('G', "--.");
        EN_TO_MORSE.put('H', "....");
        EN_TO_MORSE.put('I', "..");
        EN_TO_MORSE.put('J', ".---");
        EN_TO_MORSE.put('K', "-.-");
        EN_TO_MORSE.put('L', ".-..");
        EN_TO_MORSE.put('M', "--");
        EN_TO_MORSE.put('N', "-.");
        EN_TO_MORSE.put('O', "---");
        EN_TO_MORSE.put('P', ".--.");
        EN_TO_MORSE.put('Q', "--.-");
        EN_TO_MORSE.put('R', ".-.");
        EN_TO_MORSE.put('S', "...");
        EN_TO_MORSE.put('T', "-");
        EN_TO_MORSE.put('U', "..-");
        EN_TO_MORSE.put('V', "...-");
        EN_TO_MORSE.put('W', ".--");
        EN_TO_MORSE.put('X', "-..-");
        EN_TO_MORSE.put('Y', "-.--");
        EN_TO_MORSE.put('Z', "--..");

        // Digits 0-9 (optional but useful)
        EN_TO_MORSE.put('0', "-----");
        EN_TO_MORSE.put('1', ".----");
        EN_TO_MORSE.put('2', "..---");
        EN_TO_MORSE.put('3', "...--");
        EN_TO_MORSE.put('4', "....-");
        EN_TO_MORSE.put('5', ".....");
        EN_TO_MORSE.put('6', "-....");
        EN_TO_MORSE.put('7', "--...");
        EN_TO_MORSE.put('8', "---..");
        EN_TO_MORSE.put('9', "----.");
    }

    /**
     * Converts English text to Morse code.
     * - Letters are separated by a single space
     * - Words are separated by " / "
     *
     * Example: "HEJ" -> ".... . .---"
     * Example: "SOS HELP" -> "... --- ... / .... . .-.. .--."
     */
    public String toMorse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return "";
        }

        StringBuilder out = new StringBuilder();
        boolean firstToken = true;

        // Split by one-or-more spaces so multiple spaces don’t break it
        String[] words = trimmed.split("\\s+");

        for (String word : words) {
            // Word separator between words
            if (!firstToken) {
                out.append(" / ");
            }

            for (int i = 0; i < word.length(); i++) {
                char c = Character.toUpperCase(word.charAt(i));

                String morse = EN_TO_MORSE.get(c);
                if (morse == null) {
                    throw new IllegalArgumentException("Unsupported character: " + c);
                }

                if (i > 0) out.append(' ');
                out.append(morse);
            }

            firstToken = false;
        }

        return out.toString();
    }
}
