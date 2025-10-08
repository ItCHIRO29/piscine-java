
import java.util.List;

public interface NumericBaseObserver {
    void updateState(int a);
    List<String> getEvents();
}