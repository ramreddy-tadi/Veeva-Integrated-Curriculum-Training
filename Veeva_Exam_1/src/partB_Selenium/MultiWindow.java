package partB_Selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.Set;
public class MultiWindow {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("Parent Title " + driver.getTitle());
        String par = driver.getWindowHandle();
        driver.findElement(By.xpath("//button[text()='New Tab']")).click();
        Set<String> ws = driver.getWindowHandles();
        for (String w : ws) {
            if (!w.equals(par)) {
                driver.switchTo().window(w);
                System.out.println("Child Title " + driver.getTitle());
                driver.close();
            }
        }
        driver.switchTo().window(par);
        Thread.sleep(5000);
        System.out.println("Parent Title " + driver.getTitle());
        driver.close();
    }
}