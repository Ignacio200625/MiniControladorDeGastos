package TestDaos;

import java.util.ArrayList;
import java.util.Date;

import Daos.CategoriaDao;
import Daos.GastoDao;
import Model.Categoria;
import Model.Gasto;
import oracle.sql.DATE;

public class TestGastoDao {

	public static void main (String [] args) {
		
		ArrayList <Gasto> gastos = new ArrayList<Gasto>();
		
		GastoDao  dao = new GastoDao();
		
		CategoriaDao dao2= new CategoriaDao();
		
		Categoria categoria= dao2.findCategoriaBydId(1);
		
		gastos=dao.findAllGastos();
		
		dao.imprimirArrays(gastos);
		
		Gasto gasto =dao.findGastoById(1);
		
		System.out.println(gasto.toString());
		
		gastos=dao.findGastosByImporte(7.2);
		
		System.out.println("aqui");
		
		dao.imprimirArrays(gastos);
		
		gastos=dao.findByCategoria(categoria);
		
		dao.imprimirArrays(gastos);

		System.out.println(dao.sumByCategoria(categoria));
		
		System.out.println(dao.mediaDia());
		
		Date date = new Date();
		
		Gasto gasto2 = new Gasto("concepto",3.2,categoria,3,date);
		
		try {
			System.out.println(dao.insertNewGasto(gasto));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
