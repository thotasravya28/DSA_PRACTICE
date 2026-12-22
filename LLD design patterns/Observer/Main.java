package Observer;

public class Main {
    public static void main(String[] args) {
        Targetclass targetclass = new Targetclass("Tech Channel", "12345");
        Observer1 observer1a = new Observer1("John Doe", "001");
        Observer1 observer1b = new Observer1("Jane Smith", "002");

        targetclass.addObserver(observer1a);
        targetclass.addObserver(observer1b);

        targetclass.updateVideo("New Video Title", "New Video File");

        Observer2 observer2a = new Observer2("Alice Johnson", "003");
        targetclass.addObserver(observer2a);

        targetclass.updateVideo("Another Video Title", "Another Video File");
    }
}