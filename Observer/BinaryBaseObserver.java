
import java.util.ArrayList;
import java.util.List;

public class BinaryBaseObserver implements NumericBaseObserver {
    // private List<String> events;
    private final List<String> events = new ArrayList<>();

    @Override
    public void updateState(int state) {
        this.events.add(Integer.toString(state, 2));
    }
    @Override 
    public List<String> getEvents() {
        return this.events;
    }
}