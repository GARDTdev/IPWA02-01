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
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class GeisternetzDAO {

	public List dbAktualisieren() { // Collection von Netzen abrufen
		EntityManager em = DatenbankDAO.getEntityManager();
		Query q = em.createQuery("select a from Geisternetz a");

		List<Geisternetz> tt = q.getResultList();

		em.close();
		return tt;
	}

	public Geisternetz getNetz(int id) { // Einzelnes Netz abrufen
		EntityManager em = DatenbankDAO.getEntityManager();
		Geisternetz n = new Geisternetz();

		try {
			Query q = em.createQuery("SELECT a FROM Geisternetz a WHERE a.id = :id");
			q.setParameter("id", id);

			Geisternetz tt = (Geisternetz) q.getSingleResult();

			return tt;

		} catch (Exception e) {
		} finally {
			em.close();
		}

		return n;
	}

	public void hinzufuegen(Geisternetz netz, Benutzer bn, boolean angemeldet) { // hinzufügen vom neuen Netz
		EntityManager em = DatenbankDAO.getEntityManager();
		EntityTransaction t = em.getTransaction();

		if (!angemeldet) { // Wenn User nicht angemeldet ist

			try { //wird zunächst ausgelesen ob Benutzer vorhanden ist, 
				//da dies der Standardfall ist nach der ersten anonymen Meldung.
				t.begin();
				Benutzer user = em.createQuery("SELECT b FROM Benutzer b WHERE b.name = :login ", Benutzer.class)
						.setParameter("login", "Anonym").getSingleResult();
				netz.setMelder(user);
				em.merge(user);
				em.persist(netz);
				t.commit();
			} catch (Exception e) { // Sofern zum ersten Mal ein Anonymer Eintrag getätigt wurde, 
				//wird einmalig die Exception geworfen und ein neuer Benutzer Anonym wird erstellt.

				t.rollback();
				t.begin();

				Benutzer cop = new Benutzer();
				cop.setName("Anonym");

				netz.setMelder(cop);

				em.persist(cop);
				em.persist(netz);

				t.commit();

			} finally {
				em.close();
			}
		} else { //Wenn User angemeldet ist

			t.begin();
			netz.setMelder(bn);
			em.merge(bn);
			em.persist(netz);
			t.commit();
			em.close();
		}
	}

	public void dbBergung(Geisternetz gz) { // Netz wird geborgen
		EntityManager em = DatenbankDAO.getEntityManager();
		EntityTransaction t = em.getTransaction();
		t.begin();
		em.merge(gz);
		t.commit();
		em.close();

	}

}
