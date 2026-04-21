package geisternetz_java;

import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.*;


@Entity
public class Geisternetz {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long ID;

	// GPS-Koordinaten
	private double latitude;
	private double longitude;
	// größe des Netztes in m2
	private int m2;
	// status des Netzes
	private int status;

	// Person die das Netz gemeldet hat
	@ManyToOne
	private Benutzer melder;

	// Person die das Netz bergen will
	@ManyToOne
	private Benutzer bergender;



	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public int getM2() {
		return m2;
	}

	public void setM2(int m2) {
		this.m2 = m2;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Geisternetz() {

	}

	public long getId() {
		return this.ID;
	}

//Methode um den int Status als String in Wort zurückzugeben
	public String getStatusdef(int x) {

		String[] statusdefs = { "wurde geborgen", // [0] ;
				"ist verschollen", // [1]
				"ist gemeldet", // [2]
				"in bergung",// [3]
		};

		return statusdefs[x];

	}

	public Benutzer getMelder() {
		return melder;
	}

	public void setMelder(Benutzer melder) {
		this.melder = melder;
	}

	public Benutzer getBergender() {
		return bergender;
	}

	public void setBergender(Benutzer bergender) {
		this.bergender = bergender;
	}

}
