package br.com.infnet.ex4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;

public class SeleniumTestLogin
{

    public static String gerarEmail() {
        String uniqueID = UUID.randomUUID().toString().substring(0, 8);
        return "teste" + uniqueID + "@gmail.com";
    }

    public static void main(String[] args)
    {
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

        try {
            // 1 - vai pra pagina
            driver.get("http://www.automationpractice.pl/index.php");

            // 2 - Espera botao de login
            WebElement botaoLogin = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div/div[1]/header/div[2]/div/div/nav/div[1]/a"))
            );
            botaoLogin.click();

            // 2 - Espera input digitar email
            WebElement criarConta = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"email_create\"]"))
            );


            // 3 -Digita email e redireciona pra parte de login (EMAIL GERADO ALEATORIO)
            String email = gerarEmail();
            criarConta.sendKeys(email);
            criarConta.sendKeys(Keys.ENTER);

            // 4 - Selecionar Gênero
            WebElement selecionarGenero = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"id_gender1\"]"))
            );
            selecionarGenero.click();

            // 5 - Digitar nome
            WebElement digitarNome = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"customer_firstname\"]"))
            );
            digitarNome.sendKeys("SylvioTeste");
            digitarNome.sendKeys(Keys.ENTER);

            // 6 - Digitar sobrenome
            WebElement digitarSobrenome = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"customer_lastname\"]"))
            );
            digitarSobrenome.sendKeys("SylvioTesteSobrenome");
            digitarSobrenome.sendKeys(Keys.ENTER);

            // 6 - Digitar senha
            WebElement digitarSenha = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"passwd\"]"))
            );
            digitarSenha.sendKeys("SenhaTeste@123");
            digitarSenha.sendKeys(Keys.ENTER);

            // 6 ---------- Digitar aniversario --------------
            // Selecionar o dia
            WebElement diaElement = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"days\"]"))
            );
            Select dia = new Select(diaElement);
            dia.selectByValue("14");

            // Selecionar o mês
            WebElement mesElement = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"months\"]"))
            );
            Select mes = new Select(mesElement);
            mes.selectByVisibleText("December ");

            // Selecionar o ano
            WebElement anoElement = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"years\"]"))
            );
            Select ano = new Select(anoElement);
            ano.selectByValue("2005");


            // 7 - Registrar
            WebElement registrar = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div/div[2]/div/div[3]/div/div/form/div[2]/button/span"))
            );
            registrar.click();

            // ----console ----
            System.out.println("E-mail usado no cadastro: " + email);

            // 8 - logout
            WebElement logout = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div/div[1]/header/div[2]/div/div/nav/div[2]/a"))
            );
            logout.click();


            // 9 - login email
            WebElement loginEmail = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"email\"]"))
            );
            loginEmail.sendKeys("teste0001@gmail.com");
            loginEmail.sendKeys(Keys.RETURN);

            // 9 - login senha
            WebElement loginSenha = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"passwd\"]"))
            );
            loginSenha.sendKeys("SenhaTeste@123");
            loginSenha.sendKeys(Keys.ENTER);



        }




        catch (Exception e) {
            System.out.println("erro: " + e.getMessage());
        }
        finally {
            driver.quit();
        }



    }


}//
