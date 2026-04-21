package geisternetz_java;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AbortProcessingException;
import jakarta.faces.event.ComponentSystemEvent;
import jakarta.faces.validator.ValidatorException;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

@Named
@RequestScoped
public class RegisterController implements Serializable {

	private Benutzer benutzer = new Benutzer();
	private BenutzerDAO db = new BenutzerDAO();

	public RegisterController() {

	}

	public Benutzer getBenutzer() {
		return benutzer;
	}

	public void setBenutzer(Benutzer benutzer) {
		this.benutzer = benutzer;
	}

	public String benutzerErstellen() {
		if (!this.benutzer.getName().equals("Anonym")) { // Nutzer wird nur erstellt wenn er nicht Anonym heißt bei der
															// Registrierung
			db.hinzufuegen(this.benutzer);
			return "registrieren";
		} else {
			FacesContext.getCurrentInstance().addMessage("registrierenmsg",
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Diesen Namen dürfen Sie nicht verwenden!", "registrierenmsg"));
			return "registrieren";
		}

	}

}
