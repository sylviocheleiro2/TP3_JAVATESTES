package br.com.infnet.ex7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScreenshotExample {
    public static void main(String[] args) throws IOException {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        // Abrir a página
        driver.get("http://www.automationpractice.pl/index.php");

        // Captura screenshot da página inteira
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Salvar no sistema de arquivos
        FileUtils.copyFile(screenshot, new File("screenshots/fullpage.png"));

        driver.quit();
    }
}

