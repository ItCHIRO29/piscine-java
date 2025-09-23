// package DoOp;

public class DoOp {
    public static String operate(String[] args) {
        if (args.length > 3 || args.length < 3) {
            return "Error";
        }
        int res;
        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[2]);
        switch (args[1]) {
            case "+":
                res = x + y;
                break;
            case "-":
                res = x - y;
                break;
            case "*":
                res = x * y;
                break;
            case "/":
                if (y == 0) {
                    return "Error";
                }
                res = x / y;
                break;
            case "%":
                if (y == 0) {
                    return "Error";
                }
                res = x % y;
                break;
            default:
                return "Error";
            // break;
        }
        // }

        return Integer.toString(res);
    }

    public static void main(String[] args) {
        System.out.println(operate(new String[] { "1", "+", "2" }));
        System.out.println(operate(new String[] { "1", "-", "1" }));
        System.out.println(operate(new String[] { "1", "%", "0" }));
        System.out.println(operate(new String[] { "1", "*", "15" }));
        System.out.println(operate(new String[] { "10", "/", "2" }));
        System.out.println(operate(args));
    }
}
