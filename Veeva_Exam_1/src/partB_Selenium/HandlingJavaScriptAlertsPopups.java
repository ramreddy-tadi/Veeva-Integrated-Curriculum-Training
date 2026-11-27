package partB_Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class HandlingJavaScriptAlertsPopups {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("http://testautomationpractice.blogspot.com/");
        driver.findElement(By.id("confirmBtn")).click();
        Alert alert = driver.switchTo().alert();
        Thread.sleep(5000);
        System.out.println(alert.getText());
        alert.accept();
        driver.findElement(By.id("promptBtn")).click();
        alert.sendKeys("Automation Test");
        Thread.sleep(5000);
        alert.dismiss();
        driver.close();
    }
}
