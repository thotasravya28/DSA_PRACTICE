package State;

public class Main {

    public static void main(String[] args) {
        TrafficContext trafficContext = new TrafficContext();
        System.out.println("Initial State: " + trafficContext.getColour());

        for (int i = 0; i < 5; i++) {
            trafficContext.nextState();
            System.out.println("Current State: " + trafficContext.getColour());
        }
    }
    
}
