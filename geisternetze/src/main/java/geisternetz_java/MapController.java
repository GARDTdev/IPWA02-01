package geisternetz_java;

import org.primefaces.event.map.OverlaySelectEvent;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;
import jakarta.inject.Inject;
import java.io.Serializable;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.*;

@Named
@ViewScoped
public class MapController implements Serializable {

	private MapModel advancedModel;
	private Marker marker;

	private GeisternetzDAO gz = new GeisternetzDAO();
	private List<Geisternetz> zwischentabelle;

	private Geisternetz netz = new Geisternetz(); // Das Lesende Objekt aus der Karte
	private Geisternetz netzschreiben = new Geisternetz(); // Objetzt zum persestieren

	@Inject
	private LoginController log;

	// statusfarben
	private String[] dot = { "https://maps.google.com/mapfiles/ms/micons/green-dot.png", // geborgen [0] ;
			"https://maps.google.com/mapfiles/ms/micons/red-dot.png", // verschollen [1] ;
			"https://maps.google.com/mapfiles/ms/micons/blue-dot.png", // gemeldet [2] ;
			"https://maps.google.com/mapfiles/ms/micons/yellow-dot.png", }; // bergung [3] ;

	public MapController() {
	}

	@PostConstruct // Wird beim erstellen der Bean direkt ausgeführt.
	public void init() {
		advancedModel = new DefaultMapModel();

		if (!log.getLoging()) {
			karteLaden(0);
		} else {
			karteLaden(log.getFiltereigenschaften());
		}

	}

	public void karteLaden(int filter) { // Karte wird mit den Dots gefüllt // Alle Dots werden angezeigt
		log.setFiltereigenschaften(filter); //filterstatus wird zwischengespeichert
		advancedModel = new DefaultMapModel();
		zwischentabelle = gz.dbAktualisieren();

		if (filter == 0) { // Alle Dots werden angezeigt
			for (Geisternetz x : zwischentabelle) {
				advancedModel.addOverlay(new Marker(new LatLng(x.getLatitude(), x.getLongitude()),
						String.valueOf(x.getId()), "", dot[x.getStatus()])); // abhängig vom status (int) wird der
																				// entsprechende dot farblich gesetzt

			}
		}
		if (filter == 1) { // Nur Dots die man noch bergen kann anzeigen
			for (Geisternetz x : zwischentabelle) {
				if (x.getBergender() == null) {
					advancedModel.addOverlay(new Marker(new LatLng(x.getLatitude(), x.getLongitude()),
							String.valueOf(x.getId()), "", dot[x.getStatus()])); // abhängig vom status (int) wird der
																					// entsprechende dot farblich
																					// gesetzt

				}
			}
		}

		if (filter == 2) { // Nur Dots die in Bergung sich befinden
			for (Geisternetz x : zwischentabelle) {
				if (x.getBergender() != null && x.getStatus() != 0 && x.getStatus() != 1) {
					advancedModel.addOverlay(new Marker(new LatLng(x.getLatitude(), x.getLongitude()),
							String.valueOf(x.getId()), "", dot[x.getStatus()])); // abhängig vom status (int) wird der
																					// entsprechende dot farblich
																					// gesetzt

				}
			}
		}
		// return "geisternetzkarte"; //?faces-redirect=true

	}

	public MapModel getAdvancedModel() {
		return advancedModel;
	}

	public void onMarkerSelect(OverlaySelectEvent event) { // wird beim klicken des Markers ausgeführt
		System.out.println("Du hast mich angeklickt");
		marker = (Marker) event.getOverlay();
		if (marker != null) {
			System.out.println("Markerid:" + marker.getTitle());

			// Geisternetz zwischentabelle1 =
			// gz.getNetz(Integer.parseInt(marker.getTitle()));
			// List<Geisternetz> zwischentabelle1 = gz.dbAktualisieren();

			netz = gz.getNetz(Integer.parseInt(marker.getTitle()));
			// netz = new Geisternetz(zwischentabelle1.getId(),
			// zwischentabelle1.getLatitude(), zwischentabelle1.getLongitude(),
			// zwischentabelle1.getM2(), zwischentabelle1.getStatus());
			System.out.println(netz.getStatus());

		}
	}

	public String netzSpeichern(Geisternetz netzen) { // wird beim Neuen Netz anlegen ausgeführt
		netzen.setStatus(2); // automatisch wird der status 2 für gemeldet gesetzt
		gz.hinzufuegen(netzen, log.getBenutzer(), log.getLoging());
		return "geisternetzkarte?faces-redirect=true";
	}

	public Geisternetz getNetz() {
		return netz;
	}

	public Geisternetz getNetzschreiben() {
		return netzschreiben;
	}

	public void setNetzschreiben(Geisternetz netzschreiben) {
		this.netzschreiben = netzschreiben;
	}

	public void bergen(int x) { // wird aufgerufen wenn person angemeldet ist und auf netz bergen drückt wird
		System.out.println("Bergen auswahl: " + x);
		if (x == 3) {// als bergen markieren
			if (netz.getStatus() == 2) { // wenn status gemeldet ist kann erst mit bergung anfangen
				netz.setStatus(3); // wird geborgen
				netz.setBergender(log.getBenutzer());
				gz.dbBergung(netz);
			}
		}

		if (x == 0) {// als geborgen markieren
			if (netz.getStatus() == 3 && netz.getBergender().getID() == log.getBenutzer().getID()) { // nur wenn status bergen(3) ist, kann das Netz als
//geborgen(0) markeirt werden: 

				netz.setStatus(0); // wurde geborgen
				gz.dbBergung(netz);
				System.out.println("Netz wurde geborgen");
			}
		}

		// return "geisternetzkarte?faces-redirect=true";
		init(); // Damit die KArte nachdem der status der Dots geändert wird aktualisiert wird;
	}

}