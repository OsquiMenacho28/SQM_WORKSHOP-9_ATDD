import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

/**
 * @author Oscar Alfredo Menacho Silva
 * @version 1.0
 * 
 * Historia de Usuario: Yo como estudiante regular de la UCB,
 * quiero poder encontrar bibliografía relacionada a la Calidad del Software en la
 * Biblioteca Virtual de la Universidad de la Sede La Paz,
 * para poder eventualmente prestarme dicha bibliografía y aprender más sobre el tema.
 * 
 * Prueba de Aceptación / Caso de Prueba: Verificar que la Biblioteca Virtual de la UCB Sede La Paz me permita encontrar
 * bibliografía relacionada a la Calidad del Software.
 * 
 * Pasos para la prueba:
 * 1. Ingresar a la página de la UCB https://lpz.ucb.edu.bo/
 * 2. Hacer clic en el botón "Biblioteca"
 * 3. Hacer clic en el botón "Catálogo en Línea (OPAC-KOHA)"
 * 4. Insertar el tema "Calidad Software" en el buscador, seleccionar la Biblioteca "Biblioteca Central - Sede La Paz" en el dropdown de Bibliotecas y hacer clic en el botón Buscar
 * 
 * Resultado Esperado: Debe aparecer una lista de resultados relacionados a la Calidad del Software,
 * incluyendo libros, artículos y otros recursos disponibles en la Biblioteca Virtual de la UCB Sede La Paz.
 */

// Para ejecutar en la linea de comando: mvn clean compile test -Dtest=VirtualLibraryUCBLaPazTest

public class VirtualLibraryUCBLaPazTest {

    private WebDriver driver;

    @BeforeTest
    public void setDriver() throws Exception {

        String path = "D:\\Users\\usuario\\chromedriver-win64\\chromedriver.exe";

        System.setProperty("webdriver.chrome.driver", path);

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @Test
    public void searchBibliographyInVirtualLibraryUCBLaPazTest() {

        /********** 1. Preparación de la Prueba **********/

        // PASO 1. Ingresar a la página de la UCB https://lpz.ucb.edu.bo/
        System.out.println("Ingresando a la página de la UCB 'https://lpz.ucb.edu.bo/'...");

        String UCBUrl = "https://lpz.ucb.edu.bo/";
        
        driver.get(UCBUrl);

        // Esperamos 3 segundos para que cargue la página.
        try {
            System.out.println("Esperando a que la página cargue...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        /********** 2. Lógica de la Prueba **********/

        // PASO 2. Hacer clic en el botón "Biblioteca"

        WebElement libraryButton = driver.findElement(By.xpath("//*[@id=\"et-secondary-nav\"]/li[4]/a"));

        System.out.println("Haciendo clic en el botón: '" + libraryButton.getText() + "'...");

        libraryButton.click();

        // Esperamos 3 segundos para que cargue la siguiente página.
        try {
            System.out.println("Esperando a que cargue la siguiente página...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());

        // PASO 3. Hacer clic en el botón "Catálogo en Línea (OPAC-KOHA)"
        WebElement onlineCatalogButton = driver.findElement(By.xpath("//*[@id=\"menu-item-3433\"]/a"));
        
        System.out.println("Haciendo clic en el botón: '" + onlineCatalogButton.getText() + "'...");
        
        onlineCatalogButton.click();

        // Esperamos 3 segundos para que cargue la siguiente página.
        try {
            System.out.println("Esperando a que cargue la siguiente página...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // PASO 4. Insertar el tema "Calidad Software" en el buscador, seleccionar la Biblioteca "Biblioteca Central - Sede La Paz" en el dropdown de Bibliotecas y hacer clic en el botón Buscar
        WebElement librarySearchEngine = driver.findElement(By.xpath("//*[@id=\"translControl1\"]"));

        System.out.println("Insertando el tema 'Calidad Software' en el buscador...");

        librarySearchEngine.sendKeys("Calidad Software");

        // Esperamos 3 segundos para que se complete el buscador.
        try {
            System.out.println("Esperando a que se complete el buscador...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement librariesDropdown = driver.findElement(By.xpath("//*[@id=\"select_library\"]"));
        
        System.out.println("Haciendo clic en el Dropdown de Bibliotecas: '" + librariesDropdown.getText().split("\n")[0].trim() + "'...");

        librariesDropdown.click();

        // Esperamos 3 segundos para que aparezcan las Bibliotecas disponibles.
        try {
            System.out.println("Esperando a que aparezcan las Bibliotecas disponibles...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement UCBLaPazLibrary = driver.findElement(By.xpath("//*[@id=\"select_library\"]/optgroup[1]/option[1]"));

        System.out.println("Haciendo clic en la Biblioteca UCB Sede La Paz: '" + UCBLaPazLibrary.getText() + "'...");

        UCBLaPazLibrary.click();

        // Esperamos 3 segundos para que se seleccione la Biblioteca UCB Sede La Paz.
        try {
            System.out.println("Esperando a que se seleccione la Biblioteca UCB Sede La Paz...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement searchButton = driver.findElement(By.xpath("//*[@id=\"searchsubmit\"]"));

        System.out.println("Haciendo clic en el botón con ID: '" + searchButton.getAttribute("id") + "'...");

        searchButton.click();

        // Esperamos 3 segundos para que cargue la siguiente página con los resultados de la búsqueda.
        try {
            System.out.println("Esperando a que cargue la siguiente página con los resultados de la búsqueda...");
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        /********** 3. Verificación de la situación esperada - Assert **********/

        WebElement tableResultsTag = driver.findElement(By.xpath("//*[@id=\"userresults\"]"));
        WebElement libraryResults = driver.findElement(By.xpath("//*[@id=\"numresults\"]"));

        System.out.println("Verificando que se hayan encontrado resultados relacionados a la Calidad del Software en la Biblioteca Virtual de la UCB Sede La Paz...");

        Assert.assertTrue(tableResultsTag.isDisplayed());
        Assert.assertFalse(libraryResults.getText().equals("No results found!"));
    }

    @AfterTest
    public void closeDriver() throws Exception {
        driver.quit();
    }
}