package com.ecommerce.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;  // IMPORT IMPORTANT
import org.testng.annotations.Test;

import java.time.Duration;

public class NavigationTest {

    @Test
    public void testEcommerceFlow() throws Exception {

        // --- Initialisation ---
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

        // 1) Ouvrir Mytek
        driver.get("https://www.mytek.tn");
        System.out.println("Page ouverte : " + driver.getTitle());

        // 2) Rechercher “laptop”
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search"))
        );
        searchBox.sendKeys("laptop");

        WebElement searchBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
        );
        searchBtn.click();

        // 3) Sélectionner le premier produit
        WebElement produit = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a.product-item-link"))
        );

        String nomProduit = produit.getText();
        System.out.println("Produit sélectionné : " + nomProduit);

        produit.click();

        // 4) Ajouter au panier
        WebElement btnAjouter = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button.tocart"))
        );
        btnAjouter.click();

        // 5) Vérifier message succès
        WebElement msgSucces = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".noty_body, .message-success")
                )
        );
        System.out.println("Message : " + msgSucces.getText());

        // 6) Ouvrir le mini-panier
        WebElement btnPanier = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".action.showcart"))
        );
        btnPanier.click();

        // 6.1) Mini-cart visible
        WebElement miniCart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".block-minicart"))
        );

        // 6.2) Scroll dans le mini-panier
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", miniCart);

        // petite pause

        // 7) Cliquer sur “Passer à la caisse”
        WebElement btnCheckout = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("button.action.primary.checkout")
                )
        );

        // Scroll sur le bouton pour être sûr qu'il est visible
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", btnCheckout);

       

        // CLICK FORCÉ via JavaScript (résout le problème)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btnCheckout);

        System.out.println("✔ Bouton 'Passer à la caisse' cliqué !");
     // 👉 Attendre le popup de connexion
     // 👉 Attendre le popup
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("aside.modal-popup"))
        );

        // 👉 Champ email (ID = customer-email)
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("customer-email")
        ));
        emailField.clear();
        emailField.sendKeys("raiseya2002@gmail.com");

        // 👉 Champ mot de passe (ID = pass)
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("pass")
        ));
        passwordField.clear();
        passwordField.sendKeys("Raiseya1234.");

        // 👉 Bouton Connexion (ID = send2)
        WebElement btnConnexion = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("send2")
        ));

        // ⚠️ CLICK JAVASCRIPT OBLIGATOIRE SUR MYTEK
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnConnexion);

        System.out.println("✔ Connecté avec succès !");


        // 8) Vérifier que page checkout ouverte
        WebElement pagePaiement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.page-title"))
        );

        System.out.println("➡ Vous êtes sur : " + pagePaiement.getText());
        System.out.println("✔ Simulation commande terminée (sans payer).");
    }
}
