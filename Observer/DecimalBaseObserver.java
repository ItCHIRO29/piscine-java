
import java.util.ArrayList;
import java.util.List;

public class DecimalBaseObserver implements NumericBaseObserver {
    private final List<String> events = new ArrayList<>();
    @Override
    public void updateState(int state) {
        this.events.add(Integer.toString(state));
    }
    @Override 
    public List<String> getEvents() {
        return this.events;
    }
}