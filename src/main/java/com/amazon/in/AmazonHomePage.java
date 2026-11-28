package com.amazon.in;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonHomePage {

    WebDriver driver;

    @FindBy(id = "twotabsearchtextbox")
    WebElement searchBox;

    public AmazonHomePage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://www.amazon.com");
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}