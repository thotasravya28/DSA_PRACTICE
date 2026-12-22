package State.states;

import State.TrafficContext;
import State.TrafficLightState;

public class Maintainance implements TrafficLightState {

    @Override
    public void nextState(TrafficContext trafficContext) {
        System.out.println("Maintainance done, moving to Red");
        trafficContext.setState(new Red());
    }

    @Override
    public String getColour() {
        return "Maintainance";
    }
    
}