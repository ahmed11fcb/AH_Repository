package VezetaPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SignUpPage {
    WebDriver driver;
Actions action;
WebDriverWait wait;

    By Yourname ;
    By MobileNumber ;
    By EmailAddress ;
    By  MaleGenderButton ;
    By FeMaleGenderButton ;
    By FieldBirthDate ;
    By Password ;
    By AddInsurance ;
    By JoinNowButton ;

    By CalenderXpath;
    List<WebElement> BirthDateCalender;
    By PrevBy_10_Arrow ;
    By Select_Year ;
    By Select_Month;
    By Select_BirthDay;

    public SignUpPage(WebDriver driver)
    {
        this.driver=driver;
        action=new Actions(driver);
        wait=new WebDriverWait(driver , Duration.ofSeconds(3000));
        Yourname=By.xpath("//input[@id=\"formik-input__input--fullName\"]");
        MobileNumber=By.id("phoneNumber");
        EmailAddress=By.id("formik-input__input--email");
        MaleGenderButton=By.id("formik-form__radio-button--male--selector");
        FeMaleGenderButton=By.id("formik-form__radio-button--female--selector");
        FieldBirthDate=By.id("date-input__input");
        Password=By.id("formik-input__input--password");
        AddInsurance=By.xpath("//span[contains(@class,\"ToggleBtn\")]");
        JoinNowButton=By.xpath("//button[text()=\"JOIN NOW\"]");
        CalenderXpath=By.xpath("//div[contains(@class,\"react-calendar__viewContainer\")]");

        PrevBy_10_Arrow=By.xpath("//button[contains(@class,\"prev-button\")]");
        BirthDateCalender=new ArrayList<>();


    }

    public void SelectBirthDate(int year , String Month , int Day)
    {
        int DefaultYear=2025;
        int Difference_of_years=DefaultYear-year;

        while (Difference_of_years > 0)
        {
            driver.findElement(PrevBy_10_Arrow).click();
            Difference_of_years = Difference_of_years-10;
        }
        Select_Year=By.xpath("//button[contains(@class,\"years\")]");

        BirthDateCalender=driver.findElements(Select_Year);



        for(WebElement element : BirthDateCalender)
        {
            if(element.getText().equals(String.valueOf(year)))
            {
                action.moveToElement(element).click().perform();
            }
        }

        BirthDateCalender=null;
        Select_Month=By.xpath("//button[contains(@class,\"react-calendar__tile react-calendar__year-view__months__month\")]");
        BirthDateCalender=driver.findElements(Select_Month);

        for(WebElement element : BirthDateCalender)
        {
            if(element.getText().equals(Month))
            {
              action.moveToElement(element).click().perform();
              break;
            }
        }

        BirthDateCalender=null;
        Select_BirthDay=By.xpath("//button[contains(@class ,\"react-calendar__tile react-calendar__month-view__days__day\")]");
        BirthDateCalender=driver.findElements(Select_BirthDay);
        for(WebElement element : BirthDateCalender)
        {
            if(element.getText().equals(String.valueOf(Day)))
            {
                action.moveToElement(element).click().perform();
                break;
            }
        }

    }

    public void EnterSignUpData()
    {
        driver.findElement(Yourname).sendKeys("Ahmed");
        driver.findElement(MobileNumber).sendKeys("01154222743");
        driver.findElement(EmailAddress).sendKeys("ah736048@gmail.com");
        driver.findElement(MaleGenderButton).click();
        driver.findElement(FieldBirthDate).click();
        SelectBirthDate(2000,"November",14);
        driver.findElement(Password).sendKeys("Ahmed@home123");
        //driver.findElement(AddInsurance).click();
    }

    public void ClickJoinNowButton()
    {
        driver.findElement(JoinNowButton).click();
    }
}
