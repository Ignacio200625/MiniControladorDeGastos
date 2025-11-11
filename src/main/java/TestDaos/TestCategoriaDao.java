package TestDaos;

import java.util.ArrayList;

import Daos.CategoriaDao;
import Model.Categoria;

public class TestCategoriaDao {

	public static void main(String[] args) {
		
		CategoriaDao dao = new CategoriaDao();
		
		ArrayList <Categoria> categorias = new ArrayList<Categoria>();
		
		categorias=dao.findAllCategorias();
		
		dao.imprimirArrays(categorias);
		
		categorias=dao.findCategoriaByNombre("hogar");
		
		dao.imprimirArrays(categorias);
		
		Categoria categoria=dao.findCategoriaBydId(1);
		
		System.out.println(categoria.toString());
		
		

		
		
	}
	
}
