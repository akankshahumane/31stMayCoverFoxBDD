package assertion_study;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo {
  @Test
  public void a() {
	  String a = "test";
	  String b = "test1";
	  //Assert.assertEquals(a, b, "a and b are not equals");
	 // Reporter.log("a and b are equal", true);
	  Assert.assertNotEquals(a, b, "a and b are same"); 
  }
  @Test
  public void b() {
	  boolean result = true;
	Assert.assertTrue(result, "Result is not true");  
	Reporter.log("Result is true", true);;
  }
  
}
