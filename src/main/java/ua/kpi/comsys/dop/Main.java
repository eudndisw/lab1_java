package ua.kpi.comsys.dop;

public class Main {

    public static void main(String[] args) {
        NotificationProcessor processor = new NotificationProcessor();

        System.out.print(processor.process(new TextMsg("Alice", "Hello, world!")));
        System.out.println();
        System.out.print(processor.process(new ImageMsg("Bob", "https://example.com/cat.png", 512)));
        System.out.println();
        System.out.print(processor.process(new AudioMsg("Carol", 42)));
    }
}
