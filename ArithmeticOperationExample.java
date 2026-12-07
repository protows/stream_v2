//Допишите код с использованием лямбда-функций так, чтобы кроме знаков арифметических
//операций он умел обрабатывать операции min и max. Первая операция должна возвращать
//минимальный из двух аргументов, а вторая, соответственно, максимальный. 
package stream.v2.stream_v2;
import java.util.function.BiFunction;
public class ArithmeticOperationExample {
public static void main(String[] args) {
    BiFunction<Integer, Integer, Integer> plusOperation = getOperation("+");
    BiFunction<Integer, Integer, Integer> divideOperation = getOperation("/");
    BiFunction<Integer, Integer, Integer> minOperation = getOperation("min");
    BiFunction<Integer, Integer, Integer> maxOperation = getOperation("max");
    System.out.println(plusOperation.apply(5, 11));
    System.out.println(divideOperation.apply(12, 3));
    System.out.println(minOperation.apply(15, 7));
    System.out.println(maxOperation.apply(15, 7));
}
private static BiFunction<Integer, Integer, Integer> getOperation(String sign) {
switch (sign) {
    case "+": return (value1, value2) -> value1 + value2;
    case "-": return (value1, value2) -> value1 - value2;
    case "*": return (value1, value2) -> value1 * value2;
    case "/": return (value1, value2) -> value1 / value2;
    //вставьте код здесь
    case "min": return (value1, value2) ->  (value1 < value2) ? value1 : value2;
    case "max": return (value1, value2) ->  (value1 > value2) ? value1 : value2;
    default:
    throw new IllegalArgumentException("Неизвестная операция");
}
}
}
