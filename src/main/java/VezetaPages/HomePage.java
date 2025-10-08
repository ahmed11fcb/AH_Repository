package VezetaPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.tracing.opentelemetry.SeleniumSpanExporter;

import javax.print.Doc;
import javax.swing.*;
import java.util.Random;

public class HomePage {
      WebDriver driver;
     Actions action ;
      By ClickSpeciality;
      By ClickCity;
     By ClickArea;
     By ClickTextDoctorOrHosiptal;
     Random random;
     String SpcialityXpath;
     String CityXpath;
     String AreaXpath;
      By SelectSpecialityElement;
     By SelectCityElement;
      By SelectAreaElemnt;
     By SearchButton ;
     By DoctorName ;

     By SignUpButton ;
     By LoginButton;
    public HomePage(WebDriver driver)
    {
        this.driver=driver;
        ClickSpeciality= By.id("selectSpecialityDropdown");
        ClickCity=By.id("selectCityyDropdown");
        ClickArea=By.id("selectAreaDropdown");
        ClickTextDoctorOrHosiptal=By.xpath("//input[@placeholder=\"Doctor name or hospital\"]");
        random=new Random();
        action=new Actions(driver);
        int rnd=random.nextInt(1,5);
        SpcialityXpath=String.format("//ul[contains(@id,\"speciality\")]/li[position()=%d]",rnd);
        CityXpath=String.format("//ul[contains(@id,\"city\")]/li[position()=%d]",rnd);
        AreaXpath=String.format("//ul[contains(@id,\"area\")]/li[position()=%d]",rnd);
        SelectSpecialityElement=By.xpath(SpcialityXpath);
        SelectCityElement=By.xpath(CityXpath);
        SelectAreaElemnt=By.xpath(AreaXpath);
        DoctorName=By.xpath("//input[contains(@data-testid,\"search-bar__text-input-doctorNameText__text-input\")]");
        SearchButton=By.xpath("//div[contains(@data-testid,\"search-button\")]");
        SignUpButton=By.id("Header_button_link_Sign Up--false");
        LoginButton=By.id("Header_nav_link_Login--false");
    }

    public void SelectDoctorSpeciality()
    {
        driver.findElement(ClickSpeciality).click();
        action.moveToElement(driver.findElement(SelectSpecialityElement)).click().perform();

    }

    public void SelectCity()
    {
        driver.findElement(ClickCity).click();
        action.moveToElement(driver.findElement(SelectCityElement)).click().perform();
    }

    public void SelectArea()
    {
        driver.findElement(ClickArea).click();
        action.moveToElement(driver.findElement(SelectAreaElemnt)).click().perform();
    }

    public void SearchByDoctorName()
    {
        driver.findElement(DoctorName).click();
        driver.findElement(DoctorName).sendKeys("ahmed");
    }

    public void ClickSearchButton()
    {
        driver.findElement(SearchButton).click();
    }

    public void ClickSignUpButton()
    {
        driver.findElement(SignUpButton).click();
    }

    public void ClickLoginButton()
    {
        driver.findElement(LoginButton).click();
    }
}
