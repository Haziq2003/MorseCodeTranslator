package se.tayyab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MorseTranslatorTest {

    @Test
    void englishToMorse_HEJ() {
        MorseTranslator translator = new MorseTranslator();
        assertEquals(".... . .---", translator.toMorse("HEJ"));
    }

    @Test
    void englishToMorse_SOS() {
        MorseTranslator translator = new MorseTranslator();
        assertEquals("... --- ...", translator.toMorse("SOS"));
    }

    @Test
    void englishToMorse_wordsSeparatedBySlash() {
        MorseTranslator translator = new MorseTranslator();
        assertEquals("... --- ... / .... . .-.. .--.",
                translator.toMorse("SOS HELP"));
    }
}
