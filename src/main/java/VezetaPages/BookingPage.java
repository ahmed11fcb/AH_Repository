package VezetaPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class BookingPage {
    WebDriver driver;
    Actions actions;

    By PatientName ;
    By Mobile_Number ;
    By EmailAddress ;
    By BookButton;
    By CancelButton;
    public BookingPage(WebDriver driver)
    {
        this.driver=driver;
        actions=new Actions(driver);

        PatientName=By.id("fullName");
        Mobile_Number=By.id("phoneNumber");
        EmailAddress=By.id("email");
        BookButton=By.xpath("//button[contains(text(),\"Book\")]");
        CancelButton=By.xpath("//button[contains(text(),\"Cancel\")]");

    }

    public void EnterBookingData()
    {
        driver.findElement(PatientName).sendKeys("Osama");
        driver.findElement(Mobile_Number).sendKeys("01159022262");
        driver.findElement(EmailAddress).sendKeys("Example@gmail.com");
    }

    public void ClickBookButton()
    {
   actions.moveToElement(driver.findElement(BookButton)).click().perform();
    }

    public void ClickCancelButton()
    {
        driver.findElement(CancelButton).click();
    }
}
