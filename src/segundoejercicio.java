import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class segundoejercicio {

    public static void main (String[] args){
        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(4));
        dr.manage().window().maximize();

        try{

            dr.get("https://practicetestautomation.com/practice-test-login/");

            WebElement name = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
            WebElement pss = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
            WebElement boton = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit")));

            name.sendKeys("usuario_invalido");
            pss.sendKeys("Password123");
            boton.click();

            WebElement menError = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
            String mensajeError = menError.getText();

            System.out.println("El mensaje error es: "+ mensajeError);

            if(mensajeError.contains("Your username is invalid")){
                System.out.println("la prueba es correcta ");

            }else {
                System.out.println("la prueba fallo");

            }
        }finally {
            dr.quit();
        }


    }
}
