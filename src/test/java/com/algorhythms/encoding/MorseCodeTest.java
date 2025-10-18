package com.algorhythms.encoding;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class MorseCodeTest {

    private final MorseCode morseCode = new MorseCode();

    // Encode test cases
    static Stream<Arguments> encodeCases() {
        return Stream.of(
                Arguments.of("positive: SOS and trailing content contains SOS morse", "SOS ANU 12 XY", "... --- ...", false, false),
                Arguments.of("positive: single word SOS", "SOS", "... --- ...", false, false),
                Arguments.of("positive: HELLO contains H morse (....)", "HELLO", "....", false, false),
                Arguments.of("positive: numeric characters produce morse for digits", "12", ".----", false, false),
                Arguments.of("positive: punctuation", "HELLO!", "-.-.--", false, false),

                Arguments.of("edge: empty string returns empty or blank", "", "", false, true),
                Arguments.of("negative: null input should raise an exception", null, "", true, false),
                Arguments.of("negative: unsupported characters", "♠♦♣", "", true, false)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("encodeCases")
    void encode_test(String description, String input, String expectedSubstring, boolean expectException, boolean allowEmpty) {
        if (expectException) {
            assertThrows(Exception.class, () -> morseCode.encode(input), description);
        } else {
            String encoded = morseCode.encode(input);
            if (allowEmpty) {
                assertTrue(encoded == null || encoded.isEmpty() || encoded.isBlank(), description);
            } else {
                assertNotNull(encoded, description);
                assertTrue(encoded.contains(expectedSubstring),
                        () -> description + " → expected substring: \"" + expectedSubstring + "\" but got: \"" + encoded + "\"");
            }
        }
    }

    // Decode test cases
    static Stream<Arguments> decodeCases() {
        return Stream.of(
                Arguments.of("positive: decode SOS Morse", "... --- ...", "SOS", false, false),
                Arguments.of("positive: decode HELLO WORLD", ".... . .-.. .-.. --- / .-- --- .-. .-.. -..", "HELLO WORLD", false, false),
                Arguments.of("positive: decode digits", ".---- ..---", "12", false, false),
                Arguments.of("positive: decode with punctuation", ".... . .-.. .-.. --- -.-.--", "HELLO!", false, false),

                Arguments.of("edge: empty string returns empty or blank", "", "", false, true),
                Arguments.of("negative: null input should raise an exception", null, "", true, false),
                Arguments.of("negative: unsupported Morse tokens", "%% ^^^", "??", false, false)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("decodeCases")
    void decode_test(String description, String input, String expectedSubstring, boolean expectException, boolean allowEmpty) {
        if (expectException) {
            assertThrows(Exception.class, () -> morseCode.decode(input), description);
        } else {
            String decoded = morseCode.decode(input);
            if (allowEmpty) {
                assertTrue(decoded == null || decoded.isEmpty() || decoded.isBlank(), description);
            } else {
                assertNotNull(decoded, description);
                assertTrue(decoded.contains(expectedSubstring),
                        () -> description + " → expected substring: \"" + expectedSubstring + "\" but got: \"" + decoded + "\"");
            }
        }
    }
}