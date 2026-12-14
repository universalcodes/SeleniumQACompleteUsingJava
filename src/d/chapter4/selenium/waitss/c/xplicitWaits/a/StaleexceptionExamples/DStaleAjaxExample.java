package d.chapter4.selenium.waitss.c.xplicitWaits.a.StaleexceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DStaleAjaxExample {
    public static void main(String[] args) {
        ChromeDriver openGoogleBrowser = new ChromeDriver();
        openGoogleBrowser.get("F:\\Full Selenium Java Journey\\CompleteQASelenium\\htmlCodes\\Y2StaleAjexExample.html");
        WebElement findTableElement = openGoogleBrowser.findElement(By.xpath("//table[@id='employeeTable']/child::tbody/tr/td[text()='101']"));
        System.out.println(findTableElement.isDisplayed());
       WebElement clickBtn = openGoogleBrowser.findElement(By.xpath("//button[@id='refreshTableButton']"));
        clickBtn.click();
        System.out.println(findTableElement.isDisplayed());
    }
}
