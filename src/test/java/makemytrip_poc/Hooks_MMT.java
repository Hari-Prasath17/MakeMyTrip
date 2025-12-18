package makemytrip_poc;

import Utility.Base_Class;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks_MMT extends Base_Class {

    @Before
    public void browserLaunch(){
        browserStart();
    }
    @After
    public void killBrowser(){
        closeBrowser();
    }
}
