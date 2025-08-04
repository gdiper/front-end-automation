package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.DriverConfiguration;
import utilities.FrontEndOperation;

import java.time.Duration;
import java.util.List;

public class OpenBankHomePage extends GenericPage {

    private final WebDriver driver = DriverConfiguration.getDriver();
    private final JavascriptExecutor js = (JavascriptExecutor) driver;

    @FindBy(css = ".buttons-area__div-signup")
    private WebElement hazteClienteFooterButton;

    @FindBy(xpath = "//div[@class='new-user-requirements__buttons']//button[contains(text(),'¡Quiero hacerme cliente!')]")
    private WebElement quieroHacermeClienteButton;

    @FindBy(xpath = "//li[@class='ok-public-topbar__item ok-public-topbar__item-link']")
    private WebElement preguntas;

    @FindBy(xpath = "//ul[@class='ok-public-topbar__list']//span[contains(text(),'Cajeros')]")
    private WebElement cajeros;

    @FindBy(xpath = "//div[@class='ok-middle-topbar']//button[@class='mobile-menu-area__mobile-toggle']")
    private WebElement menu;

    @FindBy(xpath = "//ul[@class='ok-public-topbar__list']//span[contains(text(),'Contáctanos')]")
    private WebElement contactamos;

    @FindBy(xpath = "//li[@class='mobile-menu-area-sidebar__list__item mobile-menu-area-sidebar__list__item--with-border']//a[contains(text(),'Contáctanos')]")
    private WebElement contactamosMobile;

    @FindBy(xpath = "//li[@class='mobile-menu-area-sidebar__list__item mobile-menu-area-sidebar__list__item--with-border']//span[contains(text(),'Cuentas')]")
    private WebElement cuentasMobile;

    @FindBy(css = ".buttons-area__div-login")
    private WebElement buttonLogin;

    // Cookie Banner
    @FindBy(className = "container-cookie-modal-footer-button")
    private WebElement cookiePrimaryButton;

    @FindBy(className = "container-cookie-modal-settings__footer__all__button")
    private WebElement cookieAcceptAllSettingsButton;

    @FindBy(xpath = "//*[@data-testid='link-highlight']")
    private WebElement linkHighlight;

    @FindBy(xpath = "//*[@data-testid='link-highlight']//div//div//div//div//p//span[contains(text(),'100')]")
    private WebElement linkclick100;


    @FindBy(xpath = "//*[@data-testid='link-highlight']//div//div//div//div//p//span[contains(text(),'Bizum')]")
    private WebElement linkclinckBizum;

    @FindBy(xpath = "//*[@data-testid='link-highlight']//div[@class='Highlightstyled__HomeHighlight-sc-1gtk9ul-0 SezsD']")
    private WebElement linkclinckRecibos;


    @FindBy(xpath = "//*[@data-testid='link-highlight']//div[@class='Highlightstyled__HomeHighlight-sc-1gtk9ul-0 iePUa']")
    private WebElement linkclinckPlan;

    @FindBy(css = "[data-testid='gatsbyLink']")
    private WebElement linkGatsbyLink;


    @FindBy(css = "[data-testid='gatsbyLink'] div")
    private WebElement linkbank;

    @FindBy(css = "a[data-testid='gatsbyLink'][href*='/politica']")
    private WebElement linkPolitica;


    @FindBy(css = "a[data-testid='link-highlight'][href*= 'ofertas']")
    private WebElement linkOfertas;

    @FindBy(css = "a[data-testid='link-highlight'][href*= 'inversiones/apo']")
    private WebElement linkInversiones;

    @FindBy(css = "[data-testid='content-wrapper']")
    List<WebElement> contentWrapper;

    @FindBy(css = "[data-testid='itemsWrapper']")
    List<WebElement> testOfItemsWrapper;


    @FindBy(xpath = "//a[@data-testid='link-highlight' and contains(@href, 'pagar')]")
    private WebElement linkclinckPagar;

    @FindBy(xpath = "//a[@data-testid='gatsbyLink' and contains(@href, 'open-charity')]")
    private WebElement linkclinckCharity;

    @FindBy(xpath = "//a[@data-testid='gatsbyLink' and contains(@href, 'aviso')]")
    private WebElement linkclinckLegal;


    @FindBy(xpath = "//button[normalize-space()='Área Clientes']")
    private WebElement areaBtn;
    //button[normalize-space()='Área Clientes']

    @FindBy(css = "div[id*='passport-sidebar']")
    private WebElement passportSideBar;
    // div[id*='passport-sidebar']


    public OpenBankHomePage() {
        PageFactory.initElements(driver, this);
    }

    public boolean clickTextItemsWrapper(boolean b) {
        return testOfItemsWrapper.stream().allMatch(WebElement::isDisplayed);
    }

    public boolean visibleContentWrapper(boolean b) {
        return contentWrapper.stream().allMatch(WebElement::isDisplayed);
    }

    public void clickLinkHighlight() {
        FrontEndOperation.clickWhenVisible(linkHighlight);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLinkGatbylight() {
        FrontEndOperation.clickWhenVisible(linkGatsbyLink);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLink100() {
        FrontEndOperation.clickWhenVisible(linkclick100);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLinkBizum() {
        FrontEndOperation.clickWhenVisible(linkclinckBizum);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLinkRecibos() {
        FrontEndOperation.clickWhenVisible(linkclinckRecibos);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLinkPlan() {
        FrontEndOperation.clickWhenVisible(linkclinckPlan);
        FrontEndOperation.waitForPageReady();
    }

    public void clickLinkBank() {
        FrontEndOperation.clickWhenVisible(linkbank);
        FrontEndOperation.waitForPageReady();
    }

    public void openHome() {
        //driver.get("https://www.openbank.es/");
        FrontEndOperation.waitForPageReady();
        acceptCookies();
    }

    public void acceptCookies() {
        try {
            FrontEndOperation.clickWhenVisible(cookiePrimaryButton);
            FrontEndOperation.clickWhenVisible(cookieAcceptAllSettingsButton);
            FrontEndOperation.waitForPageReady();
        } catch (TimeoutException e) {
            System.out.println("Cookie banner not visible (timeout), proceed");
        } catch (Exception e) {
            System.out.println("Cookie management error" + e.getMessage());
        }
    }

    public void clickHazteClienteFooter() {
        FrontEndOperation.clickWhenVisible(hazteClienteFooterButton);
        FrontEndOperation.waitForPageReady();
    }

    public void clickQuieroHacermeCliente() {
        FrontEndOperation.clickWhenVisible(quieroHacermeClienteButton);
        FrontEndOperation.waitForPageReady();
    }

    public void clickPreguntas() {
        FrontEndOperation.clickWhenVisible(preguntas);
    }

    public void clickCajeros() {
        FrontEndOperation.clickWhenVisible(cajeros);
    }

    public void clickContactamos() {
        FrontEndOperation.clickWhenVisible(contactamos);
    }

    public void clickMenu() {
        FrontEndOperation.clickWhenVisible(menu);
    }

    public void clickContactamosMobile() {
        FrontEndOperation.clickWhenVisible(contactamosMobile);
    }

    public void clickCuentasMobile() {
        FrontEndOperation.clickWhenVisible(cuentasMobile);
    }

    public void clickLoginButton() {
        FrontEndOperation.clickWhenVisible(buttonLogin);
    }

    //


    public void clickLinkPolitica() {
        FrontEndOperation.clickWhenVisible(linkPolitica);
    }

    public void clickLinkOfertas() {
        FrontEndOperation.clickWhenVisible(linkOfertas);
    }

    public void clickLinkInversiones() {
        FrontEndOperation.clickWhenVisible(linkInversiones);
    }

    public void clickLinkPagar() {
        FrontEndOperation.clickWhenVisible(linkclinckPagar);
    }

    public void clickLinkCharity() {
        FrontEndOperation.clickWhenVisible(linkclinckCharity);
    }

    public void clickLinkLegal() {
        FrontEndOperation.clickWhenVisible(linkclinckLegal);
    }

    public void clickAreaBtn() {
        FrontEndOperation.clickWhenVisible(areaBtn);
    }

    public void visiblePassport() {
        FrontEndOperation.waitForVisibility(passportSideBar);
    }

}
