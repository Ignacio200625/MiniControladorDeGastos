package Daos;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;


import Model.Categoria;
import Model.Gasto;
import conexion.Conexion;

public class GastoDao {


	public GastoDao() {



	}
	
	public boolean insertNewGasto(Gasto gasto) throws Exception {
		Conexion conexion = new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		int insercionCorrecta=0;
		
		try {
			con = conexion.getConexion();			
			con.setAutoCommit(false);
			String query = "INSERT INTO  GASTO (CONCEPTO,IMPORTE,CATEGORIA_ID,DIA_SEMANA, FECHA_ALTA) VALUES (?, ?, ?, ?, ?)";
			ps = con.prepareStatement(query);
															
			ps.setString(1,gasto.getConcepto());
			ps.setDouble(2, gasto.getImporte());
			ps.setInt(3, gasto.getCategoria().getId());
			ps.setInt(4, gasto.getDiaSemana());
			Date fechaRegistro = gasto.getFechaAlta();
			if (fechaRegistro != null) {
			    ps.setTimestamp(5, new Timestamp(fechaRegistro.getTime()));
			} else {
			    ps.setTimestamp(5, null); // si es nulo
			}
			
			insercionCorrecta=ps.executeUpdate();
		
			con.commit();
	
		} catch (SQLException e) {
			e.printStackTrace();
			if(con!=null) {
			con.rollback();
			}
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}finally {
			try {
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			} catch (SQLException e) {
				throw e;
			}
		}		
		if(insercionCorrecta!=1)
			return false;		
		return true;
	}

	public Gasto findGastoById(int id) {

		Gasto gasto = null;
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		try {
			 con=conexion.getConexion();
			 
			 String query="SELECT * FROM GASTO WHERE ID=?";
			 
			 ps = con.prepareStatement(query);
			 
			 ps.setInt(1, id);

			 rs = ps.executeQuery();
			 
			 if(rs.next()) {
				 gasto = mapGasto(rs); 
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
		return gasto;

	}

	public ArrayList<Gasto> findAllGastos(){

		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();

		try {
			con=conexion.getConexion();

			String query="SELECT * FROM GASTO" ;

			ps = con.prepareStatement(query);

			rs = ps.executeQuery();

			while(rs.next()) {
				listadoGastos.add(mapGasto(rs)); 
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
		return listadoGastos;

	}
	
	public ArrayList<Gasto> findGastosByImporte(double importe){

		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();

			String query="SELECT * FROM GASTO WHERE upper(importe) LIKE upper(?)";

			ps = con.prepareStatement(query);

			ps.setObject(1, importe);

			rs = ps.executeQuery();

			while(rs.next()) {
				listadoGastos.add(mapGasto(rs)); 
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
		return listadoGastos;
	}

	public static ArrayList<Gasto> findByCategoria(Categoria categoria){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;

		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();

			String query="SELECT * FROM GASTO WHERE upper(categoria_id) LIKE upper(?)";

			ps = con.prepareStatement(query);

			ps.setObject(1, categoria.getId());

			rs = ps.executeQuery();

			while(rs.next()) {
				listadoGastos.add(mapGasto(rs)); 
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
		return listadoGastos;
		
	}
	public static BigDecimal sumAll(){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		Double total= 0.0;
		
		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();
			
			String query="select nvl(sum(importe),0) AS TOTAL from gasto";
			
			ps = con.prepareStatement(query);
			
			
			rs = ps.executeQuery();
			
			if(rs.next()) {return rs.getBigDecimal("TOTAL");};
	
			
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
		
		
		return BigDecimal.ZERO;
		
	}
	
	public static BigDecimal mediaDia(){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		Double total= 0.0;
		
		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();
			
			String query="select avg(sum(importe)) as MEDIA from gasto group by dia_semana";
			
			ps = con.prepareStatement(query);
			
			
			rs = ps.executeQuery();
			
			if(rs.next()) {return rs.getBigDecimal("MEDIA");};
			
			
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
		
		
		return BigDecimal.ZERO;
		
	}
	

	
	
	public static BigDecimal sumByCategoria( Categoria categoria){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		Double total= 0.0;
		
		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();
			
			String query="select nvl(sum(importe),0) as TOTAL from gasto where categoria_id = ? group by categoria_id "
				;
			
			ps = con.prepareStatement(query);
			
			ps.setInt(1, categoria.getId());
			
			rs = ps.executeQuery();
			
			if(rs.next()) {return rs.getBigDecimal("TOTAL");};
			
			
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
		
		
		return BigDecimal.ZERO;
		
	}
	
	public static int diaMax( ){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		Double total= 0.0;
		
		ArrayList<Gasto> listadoGastos = new ArrayList<Gasto>();
		try {
			con=conexion.getConexion();
			
			String query="select dia_semana as DIA from gasto where importe in (select max(importe) from gasto)";
			
			ps = con.prepareStatement(query);
			
			
			
			rs = ps.executeQuery();
			
			if(rs.next()) {return rs.getInt("DIA");};
			
			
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
		
		
		return 0;
		
	}
	
	
	
	

	public static Gasto mapGasto(ResultSet rs) throws SQLException {
		Gasto gasto = new Gasto();

		CategoriaDao dao = new CategoriaDao();

		Categoria categoria = dao.findCategoriaBydId(rs.getInt("CATEGORIA_ID"));

		try {
			gasto.setId(rs.getInt("ID"));
			gasto.setConcepto(rs.getString("CONCEPTO"));
			gasto.setImporte(Double.parseDouble(rs.getString("IMPORTE")));
			gasto.setCategoria(categoria);
			gasto.setDiaSemana(rs.getInt("DIA_SEMANA"));
			gasto.setFechaAlta(rs.getDate("FECHA_ALTA"));
		} catch (SQLException e) {
			System.out.println("Excepción generando Categoria");
			e.printStackTrace();
		}
		return gasto;
	}


	public static <T> void imprimirArrays(ArrayList<T> listado) {

		for(T elemento:listado) {

			System.out.println(elemento.toString());

		}

	}


}
