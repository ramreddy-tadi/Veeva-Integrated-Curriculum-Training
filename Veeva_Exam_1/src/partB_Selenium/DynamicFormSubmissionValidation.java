package partB_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DynamicFormSubmissionValidation {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://qaplayground.com/practice/forms");
        driver.findElement(By.id("login-email")).sendKeys("ram@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("12345678");
        driver.findElement(By.id("loginSubmitBtn")).click();
        String outputtex1 = driver.findElement(By.id("loginResult")).getText();
        System.out.println(outputtex1);
        WebElement ele = driver.findElement(By.id("country"));
        Select st= new Select(ele);
        st.selectByVisibleText("India");
        driver.findElement(By.id("city")).sendKeys("Kaikaram");
        driver.findElement(By.id("addressSubmitBtn")).click();
        String outputtex2 = driver.findElement(By.id("addressResult")).getText();
        System.out.println(outputtex2);
        driver.findElement(By.id("password")).sendKeys("12345678");
        driver.findElement(By.id("confirmPassword")).sendKeys("12345678");
        WebElement ele1 = driver.findElement(By.id("terms"));
        if(!driver.findElement(By.id("terms")).isSelected())
        {
            ele1.click();
        }
        driver.findElement(By.id("submitFormBtn")).click();
        String st2 = driver.findElement(By.className("forms-module__ZLwUJq__successTitle")).getText();
        if(st2.equals("Account Setup Complete!"))
        {
            System.out.println("success");
        }
        else{
            System.out.println("fail");
        }
        driver.close();
    }

}
