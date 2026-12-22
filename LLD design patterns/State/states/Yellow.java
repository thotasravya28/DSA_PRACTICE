package State.states;

import State.TrafficContext;
import State.TrafficLightState;

public class Yellow implements TrafficLightState {
    @Override 
    public void nextState(TrafficContext trafficContext) {
        System.out.println("Yellow -> Red");
        trafficContext.setState(new Red());
    }

    @Override
    public String getColour() {
        return "Yellow";
    }
    
}
