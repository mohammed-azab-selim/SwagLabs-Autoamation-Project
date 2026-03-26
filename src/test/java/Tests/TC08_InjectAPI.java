package Tests;

import Utilities.Utility;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC08_InjectAPI {


    @BeforeClass
    public void register() {
        Utility.injectRequest();
    }

    @Test
    public void login() {
    }
}
