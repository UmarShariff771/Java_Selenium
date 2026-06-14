package pages;

import base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class LoginPage extends BaseClass {
    public LoginPage() {
        PageFactory.initElements(driver, this);
    }
    @CacheLookup
    @FindAll({
            @FindBy(id = "username"),
            @FindBy(xpath = "//input[@name='username']")

    })
    private WebElement usernamefield;

    @CacheLookup
    @FindBys({
            @FindBy(id = "password"),
            @FindBy(xpath = "//input[@name='password']")
    })
    private WebElement passwordfield;

    @FindBy(id = "submit")
    private WebElement loginButton;

    public void LoginUser(String Username, String password) {
        clearField(usernamefield);
        fillTextBox(usernamefield, Username);
        clearField(passwordfield);
        fillTextBox(passwordfield, password);
        click(loginButton);
    }
}
