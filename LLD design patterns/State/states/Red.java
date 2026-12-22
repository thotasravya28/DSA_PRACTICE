package State.states;

import State.TrafficContext;
import State.TrafficLightState;

public class Red implements TrafficLightState {

    @Override
    public void nextState(TrafficContext trafficContext) {
        System.out.println("Red -> Green");
        trafficContext.setState(new Green());
    }

    @Override
    public String getColour() {
        return "Red";
    }

    
}
