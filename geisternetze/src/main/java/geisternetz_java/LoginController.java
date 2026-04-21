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
import jakarta.persistence.Transient;
import jakarta.enterprise.context.SessionScoped;
import jakarta.enterprise.context.RequestScoped;

@Named
@SessionScoped
public class LoginController implements Serializable {

	private Benutzer benutzer = new Benutzer();
	private BenutzerDAO db = new BenutzerDAO();

	private boolean loging = false;

	private int filtereigenschaften = 0; // hilfsvariable um die Filtereigenschaften zu speichern // 0 alle // 1 nur
											// Netze die man bergen kann // 2 Meine Netze die ich berge

	public LoginController() {

	}

	public Benutzer getBenutzer() {
		return benutzer;
	}

	public void setBenutzer(Benutzer benutzer) {
		this.benutzer = benutzer;
	}

	public String loging() { // wird aufgerufen wenn in der View das Anmelden gedrückt wurde
		Benutzer anmeldeBenutzer = db.loging(this.benutzer);

		if (anmeldeBenutzer != null) {
			this.benutzer = anmeldeBenutzer;
			this.loging = true;
			return "geisternetzkarte?faces-redirect=true";
		} else {
			return "geisternetzkarte";
		}

	}

	public String logout() {
		this.loging = false;
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();

		return "geisternetzkarte?faces-redirect=true";
	}

	public boolean getLoging() {
		return loging;
	}

	public void setLoging(boolean logings) {
		this.loging = logings;
	}

	public int getFiltereigenschaften() {
		return filtereigenschaften;
	}

	public void setFiltereigenschaften(int filtereigenschaften) {
		this.filtereigenschaften = filtereigenschaften;
	}

}
