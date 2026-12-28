package org.prog.Session12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class MyWebTest2 {
    @Test
    public void myWebTest2() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        AlloPage alloPage = new AlloPage(driver);

        alloPage.open();
        alloPage.search("Apple iPhone 17");
        Thread.sleep(1000);

        List<WebElement> phones = alloPage.getPhoneCards();

        for (int i = 0; i < 3; i++) {
            WebElement phone = phones.get(i);
            alloPage.hoverOverPhone(phone);

            String code = phone.findElement(By.className("product-sku__value")).getText();
            String processor = phone.findElement
                    (By.xpath(".//div[contains(@class, 'product-card__detail')]//dl[dt[contains(text(), 'Процесор')]]/dd")).getText();

            System.out.println("--------------------");
            System.out.println("Телефон" + (i + 1));
            System.out.println("Код товара: " + code);
            System.out.println("Процессор: " + processor);
            System.out.println("--------------------");
        }

        driver.quit();
    }
}
