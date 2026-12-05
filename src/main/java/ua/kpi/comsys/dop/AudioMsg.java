package ua.kpi.comsys.dop;

public record AudioMsg(String sender, int durationSeconds) implements Notification {

    public AudioMsg {
        if (sender == null || sender.isBlank()) {
            throw new IllegalArgumentException("Поле sender не може бути null або порожнім");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Поле durationSeconds має бути більшим за 0");
        }
    }
}
