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

public class DatenbankDAO {

	private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("todoAppPersistenceUnit");

	public static EntityManager getEntityManager() {
		return EMF.createEntityManager();
	}

}
