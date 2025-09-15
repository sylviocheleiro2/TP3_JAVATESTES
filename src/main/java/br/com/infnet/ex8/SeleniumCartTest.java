package br.com.infnet.ex8;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class SeleniumCartTest {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        try {
            // 1 - vai pra pagina
            driver.get("http://www.automationpractice.pl/index.php");

            // CLica no login
            WebElement btnLogin = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[1]/header/div[2]/div/div/nav/div[1]/a"))
            );
            btnLogin.click();

            // ---- Fazer login --------
            WebElement loginEmail = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"email\"]"))
            );
            loginEmail.sendKeys("teste0001@gmail.com");
            loginEmail.sendKeys(Keys.RETURN);


            WebElement loginSenha = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"passwd\"]"))
            );
            loginSenha.sendKeys("SenhaTeste@123");
            loginSenha.sendKeys(Keys.ENTER);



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

            // 9 - CLica em fechar compra
            WebElement fecharCompra = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[1]/header/div[3]/div/div/div[4]/div[1]/div[2]/div[4]/a/span"))
            );
            fecharCompra.click();

            // 10 - print carrinho de compras
            driver.get("http://www.automationpractice.pl/index.php?controller=orde");

            // Captura screenshot da página inteira
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Salvar no sistema de arquivos
            FileUtils.copyFile(screenshot, new File("ex8/carrinho.png"));

        } catch (Exception e) {
            System.out.println("erro: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
