package VezetaPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class ResultsPage {
    WebDriver driver;
    Actions action ;
    Random random;
    WebDriverWait wait;



    By ClickSpeciality;
    By ClickCity;
    By ClickArea;
    By ClickInsurance;
    By ClickTextDoctorOrHosiptal;

    String SpcialityXpath;
    String CityXpath;
    String AreaXpath;
    String InsuranceXpath;
    String ResponseDoctorCardsXpath;
    String DoctorAddressXpath;
    String DoctorPriceRangeXpath;
    String BookingDayXpath;
    String BookingTimeXpath;


    By SelectSpecialityElement;
    By SelectCityElement;
    By SelectAreaElemnt;
    By SelectInsuranceElement;
    By SearchButton ;

    By SpecialityResult;
    By ResponseDoctorCards;
    By DoctorAddress;
    By DoctorPriceRange;

    List<WebElement> BookingScheduleForDoctor;
    By BookingDay;
    By BookingTime;



    public ResultsPage(WebDriver driver)
    {
        this.driver=driver;
        ClickSpeciality=By.id("selectSpecialityDropdown");
        ClickCity=By.id("selectCityyDropdown");
        ClickArea=By.id("selectAreaDropdown");
        ClickInsurance=By.id("selectInsuranceDropdown");
        ClickTextDoctorOrHosiptal=By.xpath("//input[@placeholder=\"Doctor name or hospital\"]");

        random=new Random();
        BookingScheduleForDoctor=new ArrayList<>();
        wait=new WebDriverWait(driver, Duration.ofSeconds(1));
        action=new Actions(driver);
        int rnd=random.nextInt(1,5);
        int rand = random.nextInt(1, 3);
        SpcialityXpath=String.format("//ul[contains(@id,\"speciality\")]/li[position()=%d]",rnd);
        CityXpath=String.format("//ul[contains(@id,\"city\")]/li[position()=%d]",rnd);
        AreaXpath=String.format("//ul[contains(@id,\"area\")]/li[position()=%d]",rnd);
        InsuranceXpath=String.format("//ul[contains(@id,\"insurance\")]/li[position()=%d]",rnd);
        ResponseDoctorCardsXpath=String.format("//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][position()=%d]",rnd);
        DoctorAddressXpath=String.format("//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][position()=%d]/span/div/div[2]/span[2]/span[contains(@itemprop,\"address\")]",rnd);
        DoctorPriceRangeXpath=String.format("//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][position()=%d]/span/div/div[2]/span[2]/span[contains(@itemprop,\"price\")]",rnd);

        BookingDayXpath=ChooseDay(rand,rnd);
        BookingTimeXpath=String.format("(//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][%d]//div[contains(@class,\"DayContent\")])[%d]",rnd,rand);

        SelectSpecialityElement=By.xpath(SpcialityXpath);
        SelectCityElement=By.xpath(CityXpath);
        SelectAreaElemnt=By.xpath(AreaXpath);
        SelectInsuranceElement=By.xpath(InsuranceXpath);
        SearchButton=By.xpath("//div[contains(@data-testid,\"search-button\")]");


        SpecialityResult=By.xpath("//*[@id=\"__next\"]/div/div[1]/div[2]/div[1]/div[3]/div[2]/div[2]/div/div[1]/h2");
        ResponseDoctorCards=By.xpath(ResponseDoctorCardsXpath);
        DoctorAddress=By.xpath(DoctorAddressXpath);
        DoctorPriceRange=By.xpath(DoctorPriceRangeXpath);
        BookingDay=By.xpath(BookingDayXpath);
        BookingTime=By.xpath(BookingTimeXpath);



    }

    public boolean ValidateSpeciality()
    {
        String text1=driver.findElement(SpecialityResult).getText();
        String text2=driver.findElement(ClickSpeciality).getText();

        if(text1.equals(text2) || text2.contains(text1))
        {
            System.out.println(text1);
            return true;
        }
        else
        {
            return false;
        }

    }

    public String ChooseDay(int NumberOfDay, int DoctorNumber)
    {
        String xpath;
        if(NumberOfDay==1)
        {
            xpath=String.format("(//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][%d]//div[contains(@data-autotestid,\"day-title\")])[%d]",DoctorNumber,NumberOfDay);
        }
        else if(NumberOfDay==2)
        {
            xpath=String.format("(//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][%d]//div[contains(@data-autotestid,\"day-title\")])[%d]",DoctorNumber,NumberOfDay);

        }
        else
        {
            xpath=String.format("(//div[contains(@class,\"ialMBZ\")]/div[contains(@id,\"doctor-card\")][%d]//div[contains(@data-autotestid,\"day-title\")])[%d]",DoctorNumber,NumberOfDay);
        }

        return xpath;
    }


    public void SelectDayForBooking(String DayBooking) throws InterruptedException {
        if(DayBooking.equals("Today"))
        {
            BookingScheduleForDoctor=driver.findElements(BookingTime);
        }
        else if (DayBooking.equals("Tomorrow"))
        {
            BookingScheduleForDoctor=driver.findElements(BookingTime);
        }
        else if(DayBooking.equals(driver.findElement(By.xpath("//div[contains(@data-autotestid,\"title\") and text() != \"Today\" and text() !=\"Tomorrow\"]")).getText()))
        {
            BookingScheduleForDoctor=driver.findElements(BookingTime);
        }
        else
        {
            System.out.println("invalid Day");
        }
        System.out.println(driver.findElement(BookingDay).getText());
        String TemDay=driver.findElement(BookingDay).getText();
        for(WebElement element : BookingScheduleForDoctor)
        {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            System.out.println(element.getText());
            if(!element.getText().equals("No Available Appointments"))
            {
                if(isClickable(element))
                {
                    action.moveToElement(element).click().perform();
                }

            }
            else
            {
                if(TemDay.equals("Today"))
                {
                    TemDay="Tomorrow";
                    SelectDayForBooking(TemDay);
                    break;
                }
                else if (TemDay.equals("Tomorrow"))
                {
                   TemDay=driver.findElement(By.xpath("//div[contains(@data-autotestid,\"title\") and text() != \"Today\" and text() !=\"Tomorrow\"]")).getText();
                  SelectDayForBooking(TemDay);
                  break;
                }
                else
                {
                   TemDay="Today";
                    SelectDayForBooking(TemDay);
                    break;
                }
            }


        }




    }

    public boolean isClickable(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
