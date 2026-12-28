package org.prog.Session12;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class AlloPage {
    private WebDriver driver;

    public AlloPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.navigate().to("https://allo.ua/");
    }

    public void search(String phoneName) {
        WebElement searchInput = driver.findElement(By.id("search-form__input"));
        searchInput.sendKeys(phoneName, Keys.ENTER);
    }

    public List<WebElement> getPhoneCards() {
        return driver.findElements(By.className("product-card"));
    }

    public void hoverOverPhone(WebElement phone) {
        Actions actions = new Actions(driver);
        actions.moveToElement(phone).perform();
    }
}