package State.states;

import State.TrafficContext;
import State.TrafficLightState;

public class Green implements TrafficLightState {
    @Override 
    public void nextState(TrafficContext trafficContext) {
        System.out.println("Green -> Yellow");
        trafficContext.setState(new Yellow());
    }

    @Override
    public String getColour() {
        return "Green";
    }
    
}
