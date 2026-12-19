package d.chapter4.selenium.waitss.c.xplicitWaits.a.StaleexceptionExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public interface EAjaxCallExample {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("C:\\Users\\YogeshKamra\\IdeaProjects\\SeleniumUICrash\\html pages\\Ajax.html");
        WebElement loadingTextElement = driver.findElement(By.xpath("//*[normalize-space(.)='Loading...']"));
        System.out.println(loadingTextElement.isDisplayed());
        WebElement loadDataButton = driver.findElement(By.xpath("//*[normalize-space(.)='Load Data']"));
        System.out.println(loadDataButton.isDisplayed());
        loadDataButton.click();
        Thread.sleep(4000);  // Uncomment to Test Stale Exception as Javascript Changes the Element in 3 Seconds
        // Thread.sleep(2000);  // Uncomment to Test  No Errors as Javascript Changes the Element in 3 Seconds

        System.out.println("Checking old WebElement reference after AJAX update");
        System.out.println("Here Stale Exception Occurred");
        // System.out.println(loadingTextElement.getText());
        System.out.println(loadingTextElement.isDisplayed());

    }
}

