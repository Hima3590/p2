package pg2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {

	@Test
	public void testEven() {
		Assert.assertEquals(Result.Eodd(2),"even");
	}
	@Test
	public void testOdd() {
		Assert.assertEquals(Result.Eodd(3),"odd");
	}
}
