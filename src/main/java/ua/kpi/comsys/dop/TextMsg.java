package ua.kpi.comsys.dop;

public record TextMsg(String sender, String text) implements Notification {

    public TextMsg {
        requireNotBlank(sender, "sender");
        requireNotBlank(text, "text");
    }

    private static void requireNotBlank(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Поле " + name + " не може бути null або порожнім");
        }
    }
}
