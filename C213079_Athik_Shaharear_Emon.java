package demo1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cls1 {

    public static void main(String[] args) throws InterruptedException {

        // TODO Auto-generated method stub

        System.setProperty(
            "webdriver.chrome.driver",
            "C:\\\\\\\\\\\\\\\\Users\\\\\\\\\\\\\\\\M S EMON\\\\\\\\\\\\\\\\Downloads\\\\\\\\\\\\\\\\SQA\\\\\\\\\\\\\\\\chromedriver-win64\\\\\\\\\\\\\\\\chromedriver-win64\\\\\\\\\\\\\\\\chromedriver.exe"
        );

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://admin-dev.yalla.systems/login");

        driver.findElement(By.xpath("//*[@id=\"email\"]"))
              .sendKeys("rahadrahman@yopmail.com");

        driver.findElement(By.xpath("//*[@id=\"password\"]"))
              .sendKeys("123456789");

        //click
        driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div[2]/form/div[4]/button"))
        .click();

         Thread.sleep(10000);
        
        //sign in
         driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div[2]/form/button")).click();

          Thread.sleep(10000);
         
         
         //Add New Appointment
        driver.findElement(By.xpath("/html/body/div[2]/div/div[1]/div[2]/div/div[2]/div[1]/div[3]/ul/li[1]/div/span"))
        .click();
        Thread.sleep(10000);

        //driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div[2]/form/button")).click();

        
      //patient email
        driver.findElement(By.xpath("//*[@id=\"patientEmail\"]")).sendKeys("emonshaharear@gmail.com");
        Thread.sleep(12000); 
        
        
        //phone number
        driver.findElement(By.xpath("//*[@id=\"radix-_r_lf_\"]/div[4]/div/div[2]/div[1]/div[2]/div[1]/div[2]/div/div/div")).sendKeys("33906222");
        Thread.sleep(12000); 
        
      //patient name
        driver.findElement(By.xpath("//*[@id=\"patientName\"]")).sendKeys("emon");
        Thread.sleep(12000); 
        
        //gender
        driver.findElement(By.xpath("//*[@id=\"radix-_r_lt_\"]/div[4]/div/div[2]/div[1]/div[2]/div[2]/div[2]/button"))
        .click();
        Thread.sleep(10000);
        
        //male click
        driver.findElement(By.xpath("//*[@id=\"radix-_r_nn_\"]/div[4]/div/div[2]/div[1]/div[2]/div[2]/div[2]/button"))
        .click();
        Thread.sleep(10000);
        
       
        //Next step
        driver.findElement(By.xpath(" //*[@id=\"radix-_r_mf_\"]/div[4]/div/div[2]/div[2]/button[2]"))
        .click();
        Thread.sleep(10000);
         
        
     // Close browser
        driver.quit(); 
        
    }
}
