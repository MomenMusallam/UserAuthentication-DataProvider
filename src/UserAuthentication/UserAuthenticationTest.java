package UserAuthentication;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UserAuthenticationTest {
	
	@Test(dataProvider = "loginData")
    public void testAuthentication(String username, String password, boolean expectedResult) {

        boolean actualResult = this.authenticate(username, password);

        Assert.assertEquals(actualResult, expectedResult);
    }
	
    private boolean authenticate(String username, String password) {

        if (username == null || password == null) {
            return false;
        }

        if (username.equals("admin") && password.equals("password123")) {
            return true;
        } else {
            return false;
        }
    }
	
	
	@DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"admin", "password123", true},     // TC01: valid username and password
                {"admin", "wrongpass", false},     // TC02:wrong password
                {"wronguser", "password123", false}, // TC03: wrong username
                {"wronguser", "wrongpass", false}, // TC04: both wrong
                {"", "password123", false},        // TC05: empty username
                {"admin", "", false},              // TC06: empty password
                {"", "", false},                   // TC07: both empty
                {null, "password123", false},       // TC08:null username
                {"admin", null, false},             // TC09:null password
                {null, null, false}                 // TC10: both null
        };
    }

    

}
