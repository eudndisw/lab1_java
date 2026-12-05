package ua.kpi.comsys.dop;

public record ImageMsg(String sender, String url, int sizeKb) implements Notification {

    public ImageMsg {
        if (sender == null || sender.isBlank()) {
            throw new IllegalArgumentException("Поле sender не може бути null або порожнім");
        }
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Поле url не може бути null або порожнім");
        }
        if (sizeKb <= 0) {
            throw new IllegalArgumentException("Поле sizeKb має бути більшим за 0");
        }
    }
}
