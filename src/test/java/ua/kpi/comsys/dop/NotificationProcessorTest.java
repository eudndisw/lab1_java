package ua.kpi.comsys.dop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NotificationProcessorTest {

    private NotificationProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new NotificationProcessor();
    }

    @Test
    void processesTextMsg() {
        String expected = """
                Notification: TEXT
                From: Alice
                Message: Hello, world!
                """;
        assertEquals(expected, processor.process(new TextMsg("Alice", "Hello, world!")));
    }

    @Test
    void processesImageMsg() {
        String expected = """
                Notification: IMAGE
                From: Bob
                URL: https://example.com/cat.png (512 KB)
                """;
        assertEquals(expected, processor.process(new ImageMsg("Bob", "https://example.com/cat.png", 512)));
    }

    @Test
    void processesAudioMsg() {
        String expected = """
                Notification: AUDIO
                From: Carol
                Duration: 42 seconds
                """;
        assertEquals(expected, processor.process(new AudioMsg("Carol", 42)));
    }

    @Test
    void nullNotificationThrowsWithMessage() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> processor.process(null));
        assertEquals("Notification cannot be null", ex.getMessage());
    }
}
