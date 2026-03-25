import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActivitiesTest {
    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
       
        driver.get("https://apptest.teleforce.cx/");
        
        String taskCount = driver.findElement(By.xpath("//h3[text()='Open Tasks']/following-sibling::p")).getText();
        
        System.out.println("Teleforce Dashboard - Open Tasks: " + taskCount);
        
        driver.quit();
    }
}
