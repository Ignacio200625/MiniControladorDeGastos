package servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import Daos.CategoriaDao;
import Daos.GastoDao;
import Model.Categoria;
import Model.Gasto;

import java.io.IOException;

@WebServlet("/gastos") // ¡con barra inicial!
public class Controller extends HttpServlet {



	@Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		// PRG: redirige SIEMPRE con contextPath
		req.setCharacterEncoding("UTF-8");
		String operacion = nullSafe(req.getParameter("operacion"));
		Map<String, Object> flash = new HashMap<>();

		try {

			switch(operacion) {

			case "ALTA_GASTO":
				altaGasto(req, flash);
				break;
			case "RESUMEN_CATEGORIA":
				resumenCategoria(req, flash);
				break;
			case "ANALISIS_SEMANA":
				analisisSemana(req, flash);
				break;


			}

		}catch(Exception e) {

			flash.put("error", "Ha saltado el siguiente error: "+e.getMessage());


		}


		HttpSession session = req.getSession();
		session.setAttribute("FLASH", flash);
		resp.sendRedirect(req.getContextPath() + "/gastos");



	}

	private String nullSafe(String s) { return s == null ? "" : s.trim(); }

	public void resumenCategoria(HttpServletRequest req,Map<String,Object>flash) {



		int  categoriaId=Integer.parseInt(nullSafe(req.getParameter("categoriaId")));

		GastoDao dao= new GastoDao();


		CategoriaDao dao2 = new CategoriaDao();

		try {
			
			BigDecimal totalSemanal = dao.sumAll();

			flash.put("totalSemanal", totalSemanal);

			Categoria categoria= dao2.findCategoriaBydId(categoriaId);

			BigDecimal total = dao.sumByCategoria(categoria);

			flash.put("resumenCategoria", Map.of("categoria",categoria.getNombre(),"total",total));

		}catch(Exception e) {

			e.printStackTrace();

			flash.put("error","Ha saltado el siguiente error:"+ e.getMessage());

		}

	}

	public void altaGasto(HttpServletRequest req, Map <String,Object> flash) {

		String concepto=nullSafe(req.getParameter("concepto"));
		Double importe = Double.parseDouble(nullSafe(req.getParameter("importe")));
		int categoriaId=Integer.parseInt(nullSafe(req.getParameter("categoriaId")));
		int  diaSemana=Integer.parseInt( nullSafe(req.getParameter("diaSemana")));

		if(diaSemana <1 || diaSemana>7) {

			flash.put("error","Dia de la semana no valido");

			return;

		}

		if(concepto.isBlank()) {

			flash.put("error", "el concepto no puede estar vacio");

		}


		try {

			


			Gasto gasto = new Gasto();

			CategoriaDao dao = new CategoriaDao();

			GastoDao dao2= new GastoDao();

			Categoria categoria  =dao.findCategoriaBydId(categoriaId);

			gasto.setConcepto(concepto);

			gasto.setCategoria(categoria);

			gasto.setDiaSemana(diaSemana);

			Date date = new Date();

			gasto.setFechaAlta(date);

			gasto.setImporte(importe);

			dao2.insertNewGasto(gasto);


			flash.put("ok", "inserccion correcta");




		}catch(Exception e) {

			flash.put("error", "Ha saltado el siguiente error: "+e.getMessage());

		}


	}
	
	public void analisisSemana(HttpServletRequest req,Map<String,Object>flash) {
		
		GastoDao dao = new GastoDao();
		
		try {
			
			BigDecimal totalSemanal = dao.sumAll();

			flash.put("totalSemanal", totalSemanal);
			
			int diaMax= dao.diaMax();
			
			BigDecimal total = dao.sumAll();
			
			BigDecimal media = dao.mediaDia();
			
			flash.put("analisisSemana", Map.of("total",total,"mediaDia",media,"diaMax",diaMax));
			
		}catch(Exception e) {
			
			flash.put("error", "Ha saltado el siguiente error: "+e.getMessage());
			
		}
		
	}

	@Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		// prueba mínima: confirma que el mapping funciona
		CategoriaDao dao= new CategoriaDao();

		ArrayList <Categoria> categroias=dao.findAllCategorias();
		
		GastoDao dao2 = new GastoDao();
		
		ArrayList <Gasto>gastos = dao2.findAllGastos();

		req.setAttribute("categorias", categroias);
		
		req.setAttribute("gastos", gastos);
		

		HttpSession session = req.getSession(false);
		if (session != null) {
			Object flash = session.getAttribute("FLASH");
			if (flash != null) {
				req.setAttribute("flash", flash);
				session.removeAttribute("FLASH");
			}
		}

		req.getRequestDispatcher("/WEB-INF/views/resumen.jsp").forward(req, resp);
		
	
		
	
		
	}
}
