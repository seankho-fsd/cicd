import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

	@Test
	public void testAdd() {
		Calculator calculator = new Calculator();
		int result = calculator.add(3, 2);
		assertEquals(5, result, "The add method should return the sum of 3 and 2.");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}

}
