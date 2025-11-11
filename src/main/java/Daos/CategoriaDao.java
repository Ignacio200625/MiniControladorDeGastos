package Daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Model.Categoria;
import conexion.Conexion;





public class CategoriaDao {

	public ArrayList<Categoria> findAllCategorias(){

		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		ArrayList<Categoria> listadoCategorias = new ArrayList<Categoria>();

		try {
			con=conexion.getConexion();

			String query="SELECT * FROM CATEGORIA" ;

			ps = con.prepareStatement(query);

			rs = ps.executeQuery();

			while(rs.next()) {
				listadoCategorias.add(mapCategoria(rs)); 
			} 

		} catch (SQLException e) {
			System.out.println("Tratamiento del error");
			System.out.println(e.toString());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}	
		return listadoCategorias;

	}

	public ArrayList<Categoria> findCategoriaByNombre(String nombre){

		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		ArrayList<Categoria> listadoCategorias = new ArrayList<Categoria>();
		try {
			con=conexion.getConexion();

			String query="SELECT * FROM CATEGORIA WHERE upper(NOMBRE) LIKE upper(?)";

			ps = con.prepareStatement(query);

			ps.setObject(1, nombre);

			rs = ps.executeQuery();

			while(rs.next()) {
				listadoCategorias.add(mapCategoria(rs)); 
			} 
		} catch (SQLException e) {
			System.out.println("Tratamiento del error");
			System.out.println(e.toString());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}catch (SQLException e) {

				e.printStackTrace();
			}
		}	
		return listadoCategorias;
	}
	
	public Categoria findCategoriaBydId(int id) {
		Categoria categoria = null;
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		try {
			 con=conexion.getConexion();
			 
			 String query="SELECT * FROM CATEGORIA WHERE ID=?";
			 
			 ps = con.prepareStatement(query);
			 
			 ps.setInt(1, id);

			 rs = ps.executeQuery();
			 
			 if(rs.next()) {
				 categoria = mapCategoria(rs); 
			 } 
		} catch (SQLException e) {
			System.out.println("Tratamiento del error");
			System.out.println(e.toString());
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		return categoria;
	}


	public static Categoria mapCategoria(ResultSet rs) {
		Categoria categoria = new Categoria();

		try {
			categoria.setId(rs.getInt("ID"));
			categoria.setNombre(rs.getString("Nombre"));
		} catch (SQLException e) {
			System.out.println("Excepción generando Categoria");
			e.printStackTrace();
		}
		return categoria;
	}

	public static <T> void imprimirArrays(ArrayList<T> listado) {

		for(T elemento:listado) {

			System.out.println(elemento.toString());

		}

	}


}
