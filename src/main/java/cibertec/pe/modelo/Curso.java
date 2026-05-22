package cibertec.pe.modelo;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "tbl_Curso")

public class Curso {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cod_Curso")
	private int codigo;
	
	@Column(name = "nombre_Curso", nullable = false, length=30)
	private String nombre;
	
	@ManyToMany(mappedBy = "cursoList")
	private List<Alumno> alumno;

	public Curso() {
	}

	public Curso(int codigo, String nombre, List<Alumno> alumno) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.alumno = alumno;
	}
	

	public Curso(String nombre) {
		this.nombre = nombre;
	}

	public Curso(String nombre, List<Alumno> alumno) {
		this.nombre = nombre;
		this.alumno = alumno;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Alumno> getAlumno() {
		return alumno;
	}

	public void setAlumno(List<Alumno> alumno) {
		this.alumno = alumno;
	}
	
}
