package VezetaPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class LoginPage {
    WebDriver driver ;
    Actions action ;

    By MobileOrEmail ;
    By Password ;
    By LoginButton;
    By RememberMeButton;
    public LoginPage (WebDriver driver)
    {
        this.driver=driver;
        action=new Actions(driver);

        MobileOrEmail=By.id("formik-input__input--email");
        Password=By.id("formik-input__input--password");
        LoginButton=By.xpath("//button[text()=\"LOGIN\"]");
        RememberMeButton=By.id("login-page__remeber-me-checkbox--checkmark");
    }

    public void EnterLoginData()
    {
        driver.findElement(MobileOrEmail).sendKeys("01154222743");
        driver.findElement(Password).sendKeys("Ahmed@home123");
    }

    public void ClickOnLoginButton()
    {
        driver.findElement(LoginButton).click();
    }

    public void ClickRememberMeButton()
    {
        driver.findElement(RememberMeButton);
    }
}
