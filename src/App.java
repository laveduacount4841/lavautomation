

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
    public static void main(String[] args) throws Exception {
        WebDriver driver= new ChromeDriver();
         driver.get("https://shivohamautomation.com/");
         String expectedTitle = " Shivoham Automation Expert";

         Thread.sleep(5000);
         String actualTitle = driver.getTitle();

         System.out.println(actualTitle);
         ///System.exit(0);/// it will terminate the programme

       if(actualTitle.equals(expectedTitle)){
               System.out.println("website opened successfully");
       }
       else   {
        System.out.println("website not opened successfully");      
       }

       

       Thread.sleep(5000);
        WebElement element =      driver.findElement(By.className("btn-primary"));
              element.click();   

              Thread.sleep(5000);
              driver.findElement(By.id("close pop"));

              
              driver.findElement(By.className("navbar-brand")).click();
       // driver.close();// currently opened window
    driver.quit();/// closes all window
        }
}
 