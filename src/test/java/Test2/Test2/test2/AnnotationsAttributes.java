package Test2.Test2.test2;
import org.testng.annotations.*;



public class AnnotationsAttributes {
	
	@Test(description = "This is test case 1")
	public void testcase1()
	{
		System.out.println("Mobile login testcase");
	}
	
	@Test(description = "This is test case 2")
	public void testcase2()
	{
		System.out.println("Web login testcase2");
	}

	@Test(description = "This is test case 3")
	public void testcase3()
	{
		System.out.println("API login testcase2");
	}

}
