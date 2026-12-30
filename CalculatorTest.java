import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Method;

public class CalculatorTest {
    public static void main(String[] args) throws Exception {
        List<Float> brojevi = new ArrayList<>(Arrays.asList(4f, 5f));
        List<String> operacije = new ArrayList<>(Arrays.asList("+"));

        Method metoda = Calculator.class.getDeclaredMethod(
                "Calculate", List.class, List.class
        );

        metoda.setAccessible(true);
        metoda.invoke(null, brojevi, operacije);

        if (Calculator.finalResult == 9f) {
            System.out.println("Test je uspjesan!");
        } else {
            System.out.println("Test nije uspjesan!");
        }
    }
}