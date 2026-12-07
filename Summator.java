package stream.v2.stream_v2;
//Теперь попробуйте реализовать функциональный интерфейс самостоятельно. Допишите
//код лямбды и сохраните её в объект нужного типа.
public class Summator {
public static void main(String[] args) {
    // сохраните лямбду в переменную
    // лямбда должна складывать два целых числа
    ISummator summator = (n1, n2) -> (n1+n2);
    // допишите код, использующий лямбду
    System.out.println("Сумма 23 и 65 равна " + summator.sum(5,8));
}
}
@FunctionalInterface  //добавьте аннотацию
interface ISummator {
int sum(int n1, int n2);
}
