package d.chapter4.selenium.waitss.c.xplicitWaits.a.StaleexceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DReplacementDOMStaleExample {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("F:\\Full Selenium Java Journey\\CompleteQASelenium\\htmlCodes\\DOMReplacement.html");
        WebElement searchBox = driver.findElement(By.id("searchBox"));
        System.out.println("Old Textbox Located");
        Thread.sleep(10000);
        driver.findElement(By.id("replaceButton")).click();
        System.out.println("Textbox Replaced");
// Using OLD reference
        searchBox.sendKeys("Laptop");
    }
}