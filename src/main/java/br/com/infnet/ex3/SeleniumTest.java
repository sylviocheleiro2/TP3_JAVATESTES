package br.com.infnet.ex3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;


public class SeleniumTest {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        try {
            // 1 - vai pra pagina
            driver.get("http://www.automationpractice.pl/index.php");


            // 2 - Espera botao da pesquisa
            WebElement searchBox = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("search_query_top"))
            );


            // 3 -Digita
            searchBox.sendKeys("dresses");
            searchBox.sendKeys(Keys.RETURN);


            // "Escolhe o produto"
            WebElement productItem = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='center_column']/ul/li[3]"))
            );


            // 4 - Passo o mouse em cima do produto
            Actions actions = new Actions(driver);
            actions.moveToElement(productItem).perform();


            // 5 - Clica no "more"
            WebElement product = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"center_column\"]/ul/li[3]/div/div[2]/div[2]/a/span"))
            );
            product.click();


            // 6 - Clica no dropdown e escolhe a opt L
            WebElement dropDown = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"group_1\"]/option[3]"))
            );
            dropDown.click();


            // 7 - Escolhe a cor
            WebElement selectColor = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"color_13\"]"))
            );
            selectColor.click();


            // 8 - CLica em ADD no carrinho
            WebElement addToCart = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("add_to_cart"))
            );
            addToCart.click();


            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.className("layer_cart_product"))
            );






            // ------------- 2. Enviar Formulário de Contato ---------


            // 1 - vai pra aba de contato
            driver.get("http://automationpractice.pl/index.php?controller=contact");


            WebElement subject = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("id_contact"))
            );
            subject.sendKeys("Customer service");


            WebElement email = driver.findElement(By.id("email"));
            email.sendKeys("teste@gmail.com");


            WebElement message = driver.findElement(By.id("message"));
            message.sendKeys("Testando testando");


            WebElement sendButton = driver.findElement(By.id("submitMessage"));
            sendButton.click();


            wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector(".alert-success"))
            );
            System.out.println("Formulário enviado");

        }
        catch (Exception e) {
            System.out.println("erro: " + e.getMessage());
        }
        finally {
            driver.quit();
        }


    }


}//
