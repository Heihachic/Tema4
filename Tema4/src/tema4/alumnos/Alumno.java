package tema4.alumnos;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Crea el código para una clase de Java para el siguiente caso:
 * Un grupo de alumnos están estudiando el ciclo DAW y de cada uno de ellos queremos
 * tener los datos siguientes: nombre, DNI, localidad de residencia y fecha de nacimiento.
 * Además queremos poder contabilizar las horas que han asistido a clase. Para cada alumno
 * necesitamos calcular su edad actual a día de hoy y poder añadir horas de asistencia, poder
 * descontar horas de asistencia.
 */

public class Alumno {
	private String nombre;
	private String dni;
	private String localidadResidencia;
	private LocalDate fechaNacimiento;
	private int horasAsistidas;
	
	public Alumno(String nombre, String dni, String localidadResidencia, LocalDate fechaNacimiento) {
		this.nombre = nombre;
		this.dni = dni;
		this.localidadResidencia = localidadResidencia;
		this.fechaNacimiento = fechaNacimiento;
		this.horasAsistidas = 0;
	}

	public String getHorasAsistidas() {
		return "Las horas asistidas de " + nombre + " son " + horasAsistidas;
	}

	
	public void aumentarHorasAsistidas(int horasAsistidas) {
		this.horasAsistidas += horasAsistidas;
	}
	
	public void disminuirHorasAsistidas(int horasNoAsistidas) {
		if (this.horasAsistidas - horasNoAsistidas < 0) {
			this.horasAsistidas = 0;
		} else {
			this.horasAsistidas -= horasNoAsistidas;
		}		
	}
	
	public String edadAlumno(LocalDate fechaHoy) {
		Period edadAlumno = Period.between(fechaNacimiento, fechaHoy);
		return "La edad de " + nombre + " es " + edadAlumno.getYears() + " años.";
	}
	
	public String toString() {
		DateTimeFormatter fechaNacimientoFormateada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return String.format("Alumno [nombre = %s, dni = %s, localidadResidencia = %s, fechaNacimiento = %s, horasAsistidas = %d]\n", nombre, dni, localidadResidencia, fechaNacimiento.format(fechaNacimientoFormateada), horasAsistidas);
	}
}
