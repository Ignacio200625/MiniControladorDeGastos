package Model;

import java.util.Date;

public class Gasto {

	private int id;
	
	private String concepto;
	
	private double importe;
	
	private Categoria categoria;
	
	private int diaSemana;
	
	private Date fechaAlta;



	public Gasto(int id, String concepto, double importe, Categoria categoria, int diaSemana, Date fechaAlta) {
		super();
		this.id = id;
		this.concepto = concepto;
		this.importe = importe;
		this.categoria = categoria;
		this.diaSemana = diaSemana;
		this.fechaAlta = fechaAlta;
	}
	
	public Gasto( String concepto, double importe, Categoria categoria, int diaSemana, Date fechaAlta) {
		super();
		
		this.concepto = concepto;
		this.importe = importe;
		this.categoria = categoria;
		this.diaSemana = diaSemana;
		this.fechaAlta = fechaAlta;
	}

	public Gasto() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public int getDiaSemana() {
		return diaSemana;
	}

	public void setDiaSemana(int diaSemana) {
		this.diaSemana = diaSemana;
	}

	public Date getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}

	@Override
	public String toString() {
		return "Gasto [id=" + id + ", concepto=" + concepto + ", importe=" + importe + ", categoria=" + categoria
				+ ", diaSemana=" + diaSemana + ", fechaAlta=" + fechaAlta + "]";
	}
	
	

	
	
	
}
