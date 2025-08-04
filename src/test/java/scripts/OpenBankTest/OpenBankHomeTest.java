package scripts.OpenBankTest;

import org.junit.jupiter.api.Test;
import pages.OpenBankHomePage;
import scripts.GenericTest;
import utilities.FrontEndOperation;


public class OpenBankHomeTest extends GenericTest<OpenBankHomePage> {

    OpenBankHomePage openPage = new OpenBankHomePage();

 /*
   Accessibility=false;
   Application=openb;
   Browser=chrome;
   Language=es-ES;
   Platform=web;
   Provider=local;
   Resolution=1280x1024

    @Test
    @Country()
    @TestCase(
    ids={},
    country = '',
    language='es-ES',
    CheckList={
            @Check(assertionName)="",jiraTestid=""),
    })

    public void shouldNavigateToRegistrationFlow() {
        controller.openHome();
        controller.clickHazteClienteFooter();
        controller.clickQuieroHacermeCliente();
    }

    @Test
    public void shouldAccessPreguntasSection() {
        controller.openHome();
        controller.clickPreguntas();
    }

    @Test
    public void shouldAccessContactanosSection() {
        controller.openHome();
        controller.clickContactamos();
    }

    @Test
    public void shouldAccessCajerosSection() {
        controller.openHome();
        controller.clickCajeros();
    }

    @Test
    public void shouldAccessLoginSection() {
        controller.openHome();
        controller.clickLoginButton();
    }


    @Test
    public void shouldAccessLinkLight() {
        controller.openHome();
        controller.clickLinkHighlight();
    }



    @Test
    public void shouldAccessLink100() {
        controller.openHome();
        controller.clickLink100();
    }

    @Test
    public void shouldAccessLinkBizum() {
        controller.openHome();
        controller.clickLinkBizum();
    }

    @Test
    public void shouldAccessLinkRecibos() {
        controller.openHome();
        controller.clickLinkRecibos();
    }

    @Test
    public void shouldAccessLinkPlan() {
        controller.openHome();
        controller.clickLinkPlan();
    }

    @Test
    public void shouldAccessLinkPolitica() {
        controller.openHome();
        controller.clickLinkPolitica();
    }

    @Test
    public void shouldAccessLinkOfertas() {
        controller.openHome();
        controller.clickLinkOfertas();
    }

    @Test
    public void shouldAccessLinkInversiones() {
        controller.openHome();
        controller.clickLinkInversiones();
    }

    @Test
    public void shouldAccessLinkPagar() {
        controller.openHome();
        controller.clickLinkPagar();
    }

    @Test
    public void shouldAccessLinkCharity() {
        controller.openHome();
        controller.clickLinkCharity();
    }

    @Test
    public void shouldAccessLinkLegal() {
        controller.openHome();
        controller.clickLinkLegal();
    }

  */

    @Test
    public void verifyItemsWrapper() {
        controller.openHome();
        controller.clickTextItemsWrapper(true);
    }

    @Test
    public void verifyContentWrapper() {
        controller.openHome();
        controller.visibleContentWrapper(true);

    }

    @Test
    public void verifyVisiblePassport() {
        controller.openHome();
        controller.clickAreaBtn();
        controller.visiblePassport();
    }
}







