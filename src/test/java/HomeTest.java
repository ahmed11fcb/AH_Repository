import VezetaPages.*;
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
    LoginPage loginPage;
    BookingPage bookingPage;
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

    @Test
    public void TestLogin()
    {
        homepage.ClickLoginButton();
        loginPage=new LoginPage(driver);
        loginPage.EnterLoginData();
        loginPage.ClickOnLoginButton();
    }
    @Test
    public void TestSignUp()
    {
        homepage.ClickSignUpButton();
        signUpPage=new SignUpPage(driver);
        signUpPage.EnterSignUpData();
        signUpPage.ClickJoinNowButton();
    }
    @Test
    public void HomePageTest()
    {
        homepage.SelectDoctorSpeciality();
        homepage.SelectCity();
        homepage.SelectArea();
        homepage.SearchByDoctorName();
        homepage.ClickSearchButton();
    }
    @Test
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
    @Test
    public void TestBooking() throws InterruptedException {
        homepage.SelectDoctorSpeciality();
        homepage.SelectCity();
        homepage.SelectArea();
        homepage.ClickSearchButton();
        resultsPage=new ResultsPage(driver);
        resultsPage.SelectDayForBooking("Today");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));

        bookingPage=new BookingPage(driver);
        bookingPage.EnterBookingData();
        bookingPage.ClickBookButton();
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
