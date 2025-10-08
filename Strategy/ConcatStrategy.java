public class ConcatStrategy implements OperationStrategy {
    @Override
    public int execute(int a  , int b) {
        String temp = Integer.toString(a) + Integer.toString(a); 
        return Integer.parseInt(temp);
    }
}