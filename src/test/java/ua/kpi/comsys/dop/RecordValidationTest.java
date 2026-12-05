package ua.kpi.comsys.dop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class RecordValidationTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t", "\n"})
    void textMsgRejectsBlankSender(String s) {
        assertThrows(IllegalArgumentException.class, () -> new TextMsg(s, "hi"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void textMsgRejectsBlankText(String s) {
        assertThrows(IllegalArgumentException.class, () -> new TextMsg("bob", s));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void imageMsgRejectsBlankSender(String s) {
        assertThrows(IllegalArgumentException.class, () -> new ImageMsg(s, "http://x/y.png", 10));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void imageMsgRejectsBlankUrl(String s) {
        assertThrows(IllegalArgumentException.class, () -> new ImageMsg("bob", s, 10));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void imageMsgRejectsNonPositiveSize(int size) {
        assertThrows(IllegalArgumentException.class, () -> new ImageMsg("bob", "http://x/y.png", size));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "\t"})
    void audioMsgRejectsBlankSender(String s) {
        assertThrows(IllegalArgumentException.class, () -> new AudioMsg(s, 5));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void audioMsgRejectsNonPositiveDuration(int d) {
        assertThrows(IllegalArgumentException.class, () -> new AudioMsg("bob", d));
    }

    @Test
    void validRecordsAreCreatedAndEqualByValue() {
        assertEquals(new TextMsg("a", "b"), new TextMsg("a", "b"));
        assertEquals(new ImageMsg("a", "u", 1), new ImageMsg("a", "u", 1));
        assertEquals(new AudioMsg("a", 1), new AudioMsg("a", 1));
        assertEquals("a", new TextMsg("a", "b").sender());
        assertEquals("b", new TextMsg("a", "b").text());
        assertEquals("u", new ImageMsg("a", "u", 7).url());
        assertEquals(7, new ImageMsg("a", "u", 7).sizeKb());
        assertEquals(3, new AudioMsg("a", 3).durationSeconds());
    }
}
