package State.states;

import State.TrafficContext;
import State.TrafficLightState;

public class Blinking implements TrafficLightState {
    @Override
    public void nextState(TrafficContext trafficContext) {
        System.out.println("Blinking -> Maintenance");
        trafficContext.setState(new Maintainance());
    }

    @Override
    public String getColour() {
        return "Blinking";
    }

}