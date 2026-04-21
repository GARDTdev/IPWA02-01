package geisternetz_java;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.enterprise.context.*;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.faces.view.ViewScoped;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.inject.Inject;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

public class BenutzerDAO {

	public Benutzer loging(Benutzer bn) { // Anmeldeversuch
		EntityManager em = DatenbankDAO.getEntityManager();
		EntityTransaction t = em.getTransaction();
		try {
			Benutzer user = em
					.createQuery("SELECT b FROM Benutzer b WHERE b.name = :login AND b.passwort = :pw", Benutzer.class)
					.setParameter("login", bn.getName()).setParameter("pw", bn.getPasswort()).getSingleResult();

			FacesContext.getCurrentInstance().addMessage("einloggen",
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Erfolgreich eingeloggt", ""));
			return user;
		} catch (Exception e) {

			FacesContext.getCurrentInstance().addMessage("einloggen",
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Anmeldedaten falsch", ""));

			return null;

		} finally {
			em.close();
		}

	}

	public void hinzufuegen(Benutzer ben) { // hinzufügen vom neuen Benutzer
		EntityManager em = DatenbankDAO.getEntityManager();
		EntityTransaction t = em.getTransaction();
		try {

			t.begin();
			em.persist(ben);
			t.commit();

			FacesContext.getCurrentInstance().addMessage("registrieren",
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Benutzer erstellt", ""));

		} catch (Exception e) {
			t.rollback();
			FacesContext.getCurrentInstance().addMessage("registrieren",
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Diese Anmeldedaten sind ungültig!", ""));

		} finally {
			em.close();
		}

	}

}
