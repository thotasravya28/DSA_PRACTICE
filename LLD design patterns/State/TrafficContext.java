package State;

import State.states.Red;

public class TrafficContext {
    private TrafficLightState state;

    public TrafficContext() {
        this.state = new Red();
    }

    public void setState(TrafficLightState state) {
        this.state = state;
    }

    public void nextState() {
        state.nextState(this);
    }

    public String getColour() {
        return state.getColour();
    }
    
}
