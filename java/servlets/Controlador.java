package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ConversorKmMillas;

import java.io.IOException;

/**
 * Servlet implementation class Controlador
 */
@WebServlet("/controlador")
public class Controlador extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controlador() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		//request.getRequestDispatcher("/WEB-INF/vistas/conversor.jsp").forward(request, response);
		
		String operacion=request.getParameter("operacion");
		//String cantidadString =request.getParameter("cantidad");
		String error="";
		double cantidad=0;
		double resultado=0;
		String unidad="";
		ConversorKmMillas conversor=new ConversorKmMillas();
		
		
		if(operacion==null || operacion.isBlank())
			request.getRequestDispatcher("/WEB-INF/vistas/conversor.jsp").forward(request, response);
		else {
			try {
				cantidad=Double.parseDouble(request.getParameter("cantidad"));
				switch(operacion) {
				case "km2millas":
						resultado=conversor.kmAMillas(cantidad);
						unidad="Millas";
						
					break;
				case "millas2km":
					resultado=conversor.MillasAKm(cantidad);
					unidad="Km";
					break;
				}
				
				request.setAttribute("resultado", resultado);
				request.setAttribute("unidad", unidad);
			}catch(NumberFormatException e){
				error="No ha introducido un valor válido";
				request.setAttribute("error", error);
			}finally {
				request.setAttribute("cantidad", request.getParameter("cantidad"));
				request.getRequestDispatcher("/WEB-INF/vistas/conversor.jsp").forward(request, response);
			}

		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
