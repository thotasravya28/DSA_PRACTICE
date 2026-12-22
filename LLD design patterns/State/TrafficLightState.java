package State;

public interface TrafficLightState {

    void nextState(TrafficContext trafficContext);
    String getColour();
    
}
