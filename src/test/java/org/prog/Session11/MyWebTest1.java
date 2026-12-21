package org.prog.Session11;

import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.Keys;

public class MyWebTest1 {
    @Test
    public void AlloUa() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://allo.ua/");
        WebElement searchInput = driver.findElement (By.id("search-form__input"));
        searchInput.sendKeys("Apple iPhone 18 Pro Max 512GB Glacier (MJXW4AF)");
        searchInput.sendKeys(Keys.ENTER);
        Thread.sleep(10000);
        driver.quit();
    }
}
