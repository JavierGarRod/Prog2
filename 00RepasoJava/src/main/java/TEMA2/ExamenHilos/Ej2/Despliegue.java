package TEMA2.ExamenHilos.Ej2;

import java.time.LocalDateTime;

public class Despliegue {
	private Equipo equipoId;
	private Double duracionMS;
	private String version;
	private LocalDateTime fechaHoraDespliegue;
	
	
	public Despliegue(Equipo equipoId, Double duracionMS, String version, LocalDateTime fechaHoraDespliegue) {
		super();
		this.equipoId = equipoId;
		this.duracionMS = duracionMS;
		this.version = version;
		this.fechaHoraDespliegue = LocalDateTime.now();
	}

	public Despliegue(Equipo equipoId, LocalDateTime fechaHoraDespliegue) {
		super();
		this.equipoId = equipoId;
		this.fechaHoraDespliegue = fechaHoraDespliegue;
	}


	public Equipo getEquipoId() {
		return equipoId;
	}
	public void setEquipoId(Equipo equipoId) {
		this.equipoId = equipoId;
	}
	public Double getDuracionMS() {
		return duracionMS;
	}
	public void setDuracionMS(Double duracionMS) {
		this.duracionMS = duracionMS;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public LocalDateTime getFechaHoraDespliegue() {
		return fechaHoraDespliegue;
	}
	public void setFechaHoraDespliegue(LocalDateTime fechaHoraDespliegue) {
		this.fechaHoraDespliegue = fechaHoraDespliegue;
	}
}
