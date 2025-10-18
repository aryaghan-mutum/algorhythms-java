package com.algorhythms.encoding;

import com.algorhythms.interfaces.Codec;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class MorseCode implements Codec<String, String> {

    private static final Map<Character, String> MORSE_MAP = new HashMap<>();
    private static final Map<String, Character> REVERSE_MORSE_MAP;

    static {
        // Letters
        MORSE_MAP.put('A', ".-");
        MORSE_MAP.put('B', "-...");
        MORSE_MAP.put('C', "-.-.");
        MORSE_MAP.put('D', "-..");
        MORSE_MAP.put('E', ".");
        MORSE_MAP.put('F', "..-.");
        MORSE_MAP.put('G', "--.");
        MORSE_MAP.put('H', "....");
        MORSE_MAP.put('I', "..");
        MORSE_MAP.put('J', ".---");
        MORSE_MAP.put('K', "-.-");
        MORSE_MAP.put('L', ".-..");
        MORSE_MAP.put('M', "--");
        MORSE_MAP.put('N', "-.");
        MORSE_MAP.put('O', "---");
        MORSE_MAP.put('P', ".--.");
        MORSE_MAP.put('Q', "--.-");
        MORSE_MAP.put('R', ".-.");
        MORSE_MAP.put('S', "...");
        MORSE_MAP.put('T', "-");
        MORSE_MAP.put('U', "..-");
        MORSE_MAP.put('V', "...-");
        MORSE_MAP.put('W', ".--");
        MORSE_MAP.put('X', "-..-");
        MORSE_MAP.put('Y', "-.--");
        MORSE_MAP.put('Z', "--..");

        // Digits
        MORSE_MAP.put('1', ".----");
        MORSE_MAP.put('2', "..---");
        MORSE_MAP.put('3', "...--");
        MORSE_MAP.put('4', "....-");
        MORSE_MAP.put('5', ".....");
        MORSE_MAP.put('6', "-....");
        MORSE_MAP.put('7', "--...");
        MORSE_MAP.put('8', "---..");
        MORSE_MAP.put('9', "----.");
        MORSE_MAP.put('0', "-----");

        // Punctuation
        MORSE_MAP.put('.', ".-.-.-");
        MORSE_MAP.put(',', "--..--");
        MORSE_MAP.put('?', "..--..");
        MORSE_MAP.put('\'', ".----.");
        MORSE_MAP.put('!', "-.-.--");
        MORSE_MAP.put('/', "-..-.");
        MORSE_MAP.put('(', "-.--.");
        MORSE_MAP.put(')', "-.--.-");
        MORSE_MAP.put('&', ".-...");
        MORSE_MAP.put(':', "---...");
        MORSE_MAP.put(';', "-.-.-.");
        MORSE_MAP.put('=', "-...-");
        MORSE_MAP.put('+', ".-.-.");
        MORSE_MAP.put('-', "-....-");
        MORSE_MAP.put('_', "..--.-");
        MORSE_MAP.put('"', ".-..-.");
        MORSE_MAP.put('$', "...-..-");
        MORSE_MAP.put('@', ".--.-.");
        MORSE_MAP.put(' ', "/"); // space as separator

        REVERSE_MORSE_MAP = createReverseMap(MORSE_MAP);
    }

    private static Map<String, Character> createReverseMap(Map<Character, String> forwardMap) {
        Map<String, Character> reverse = new HashMap<>();
        for (Map.Entry<Character, String> entry : forwardMap.entrySet()) {
            reverse.put(entry.getValue(), entry.getKey());
        }
        return Collections.unmodifiableMap(reverse);
    }

    @Override
    public String encode(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        if (input.isEmpty()) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        for (char c : input.toUpperCase().toCharArray()) {
            String morse = MORSE_MAP.get(c);
            if (morse != null) {
                encoded.append(morse).append(" ");
            } else {
                throw new IllegalArgumentException("Unsupported character: " + c);
            }

        }
        return encoded.toString().trim();
    }

    @Override
    public String decode(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }
        if (input.isEmpty()) {
            return "";
        }

        StringBuilder decoded = new StringBuilder();
        String[] tokens = input.trim().split(" ");

        for (String token : tokens) {
            Character letter = REVERSE_MORSE_MAP.get(token);
            decoded.append(letter != null ? letter : '?');
        }

        return decoded.toString();
    }
}