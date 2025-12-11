package com.ct.mobile.glue;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.step.HomeStep;
import com.ct.mobile.view.DetailsAPKView;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class HomeStepDef {
    @Given("El usuario se encuentra en la pantalla principal")
    public void elUsuarioSeEncuentraEnLaPantallaPrincipal() {
        // Implementación del paso
        assertThat(MobileDriverManager.getDriver()).isNotNull();
    }

    @When("El usuario selecciona la opcion de la lista de aplicaciones {string}")
    public void elUsuarioSeleccionaLaOpcionDeLaListaDeAplicaciones(String apk_name) {
        new HomeStep().selectApp(apk_name);

    }

    @Then("El usuario visualiza la informacion del app instalado")
    public void elUsuarioVisualizaLaInformacionDelAppInstalado() {
        new DetailsAPKView().showView();
    }
}
