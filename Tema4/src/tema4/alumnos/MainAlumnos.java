package tema4.alumnos;

import java.time.LocalDate;

public class MainAlumnos {

	public static void main(String[] args) {
		// Se crean varios alumnos
		Alumno alumno1 = new Alumno("Juan Carlos", "34566543M", "Écija", LocalDate.of(1982, 9, 17));
		Alumno alumno2 = new Alumno("Marc", "23456789L", "Écija", LocalDate.of(2005, 10, 27));
		Alumno alumno3 = new Alumno("Jesús", "98765432R", "Écija", LocalDate.of(2003, 5, 7));
		System.out.println(alumno1);
		System.out.println(alumno2);
		System.out.println(alumno3);
		
		// Se añaden horas de asistencia
		alumno1.aumentarHorasAsistidas(25);
		alumno2.aumentarHorasAsistidas(23);
		alumno3.aumentarHorasAsistidas(30);
		System.out.println(alumno1);
		System.out.println(alumno2);
		System.out.println(alumno3);
		
		// Se restan horas de asistencia
		alumno1.disminuirHorasAsistidas(19);
		alumno2.disminuirHorasAsistidas(5);
		alumno3.disminuirHorasAsistidas(9);
		System.out.println(alumno1);
		System.out.println(alumno2);
		System.out.println(alumno3);
		
		// Se calcula la edad de los alumnos
		System.out.println(alumno1.edadAlumno(LocalDate.now()));
		System.out.println(alumno2.edadAlumno(LocalDate.now()));
		System.out.println(alumno3.edadAlumno(LocalDate.now()));
		
		// Saber cuantas horas asistidas tienen cada alumno.
		System.out.println(alumno1.getHorasAsistidas());
		System.out.println(alumno2.getHorasAsistidas());
		System.out.println(alumno3.getHorasAsistidas());
	}

}
