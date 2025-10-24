package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.IGestionProduitimp;
import entities.produit;

/**
 * Servlet implementation class firstservlet1
 */
@WebServlet(urlPatterns = {"/", "/acceuil", "/search","/delete","/ajout","/update","/ajouter","/modifier"})
public class firstservlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public firstservlet1() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
    IGestionProduitimp gestion;
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		gestion=new IGestionProduitimp();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path=request.getServletPath();
		
		
		if (path.equals("/")|| path.equals("/acceuil"))
		{
			List <produit> liste=gestion.getAllProduct();
			request.setAttribute("listeproduit", liste);
		}
		else if (path.equals("/search"))
		{
			String mc = request.getParameter("mc");
			request.setAttribute("listeproduit", gestion.getProduitByNom(mc));
			request.setAttribute("mc",mc);
		}
		else if (path.equals("/delete")) {
			int id = Integer.parseInt(request.getParameter("id"));
			gestion.deleteProduct(id);
			request.setAttribute("listeproduit", gestion.getAllProduct());
		}
		else if (path.equals("/ajout")) {
		
			request.getRequestDispatcher("ajout.jsp").forward(request, response);
			return;
		}
		else if (path.equals("/ajouter")&& request.getMethod().equalsIgnoreCase("post")) {
			String nom=request.getParameter("nom");
			double prix =Double.parseDouble(request.getParameter("prix"));
			int quantite=Integer.parseInt(request.getParameter("quantite"));
			produit p= new produit(0,nom,prix,quantite);
			gestion.addProduct(p);
			request.setAttribute("listeproduit",gestion.getAllProduct());

		}
		else if (path.equals("/update")) {
			int id = Integer.parseInt(request.getParameter("id"));
			 produit p = gestion.getProduct(id);
			 request.setAttribute("produit", p);
		     request.getRequestDispatcher("updateFile.jsp").forward(request, response);
		        return;
		        
			}
		else if (path.equals("/modifier")&& request.getMethod().equalsIgnoreCase("post")) {
			int id = Integer.parseInt(request.getParameter("id"));
	        String nom = request.getParameter("nom");
	        double prix = Double.parseDouble(request.getParameter("prix"));
	        int quantite = Integer.parseInt(request.getParameter("quantite"));

	        produit p = new produit(id, nom, prix, quantite);
	        gestion.updateProduct(p);

	        request.setAttribute("listeproduit", gestion.getAllProduct());
			
		}
		request.getRequestDispatcher("NewFile.jsp").forward(request, response);
	}
	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
