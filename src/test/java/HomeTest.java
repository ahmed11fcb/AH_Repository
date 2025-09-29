import VezetaPages.Browsers;
import VezetaPages.HomePage;
import VezetaPages.ResultsPage;
import VezetaPages.SignUpPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomeTest extends Browsers {
    HomePage homepage;
    ResultsPage resultsPage;
    SignUpPage signUpPage;
    public HomeTest()
    {
        driver=new ChromeDriver();

    }
    @BeforeTest
    public void Setup()
    {
        driver.get("https://www.vezeeta.com/en");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
        homepage=new HomePage(driver);

    }
    @Test(priority = 1)
    public void TestSignUp()
    {
        homepage.ClickSignUpButton();
        signUpPage=new SignUpPage(driver);
        signUpPage.EnterSignUpData();
    }
    @Test(priority = 1)
    public void HomePageTest()
    {
        homepage.SelectDoctorSpeciality();
        homepage.SelectCity();
        homepage.SelectArea();
        homepage.ClickSearchButton();
    }
    @Test(priority = 2)
    public void ResultsPageTest()
    {
        homepage.SelectDoctorSpeciality();
        homepage.SelectCity();
        homepage.SelectArea();
        homepage.ClickSearchButton();
        resultsPage=new ResultsPage(driver);
        if(resultsPage.ValidateSpeciality())
        {
            Assert.assertTrue(true);
        }

        else
            Assert.assertTrue(false);
    }
    @Test(priority = 3)
    public void TestBooking() throws InterruptedException {
        homepage.SelectDoctorSpeciality();
        homepage.SelectCity();
        homepage.SelectArea();
        homepage.ClickSearchButton();
        resultsPage=new ResultsPage(driver);
        resultsPage.SelectDayForBooking();
    }

//    @AfterTest
//    public void Quit()
//    {
//        if(driver!=null)
//        {
//            driver.quit();
//        }
//
//    }
}
