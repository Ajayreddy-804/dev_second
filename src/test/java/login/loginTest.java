package login;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginTest {
	@Test
	public void testvalidlogin (){
		Assert.assertEquals(app.validate("admin","admin123"),"LoginSuccessful");
		
	}
	@Test
	public void testinvalidlogin (){
		Assert.assertEquals(app.validate("wrong","admin123"),"LoginUnSuccessful");
		
	}

}
