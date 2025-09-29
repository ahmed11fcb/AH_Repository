import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TestClass {
    WebDriver driver;
    By Special=By.id("selectSpecialityDropdown");
    WebElement select_specialty;
    @BeforeClass
    public void setup()
    {
        driver=new ChromeDriver();
        driver.get("https://www.vezeeta.com/en");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
    }
    @Test
    public void Selection()
    {
        int i=6;

        String str= String.format("//ul/li[contains(@data-testid,\"speciality\") and position() =%d]",i);
        By xpath =By.xpath(str);
        By button=By.id("selectSpecialityDropdown");
        WebElement Speciality_Button =driver.findElement(button);
        Speciality_Button.click();
        WebElement choice_speciality =driver.findElement(xpath);
        choice_speciality.click();



    }
}
