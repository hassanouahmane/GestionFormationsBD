package com.univ.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.dao.FormationDAO;
import com.univ.model.Formation;

/**
 * Servlet implementation class AjouterFormationServlet
 */
@WebServlet("/AjouterFormationServlet")
public class AjouterFormationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       private FormationDAO formationDAO ;
       
       public void init() {
    	   formationDAO = new FormationDAO();
       }
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AjouterFormationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        request.getRequestDispatcher("ajouter.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
        String titre = request.getParameter("titre");
        String formateur = request.getParameter("formateur");
        String duree_heures =request.getParameter("duree_heures");
        String prix =request.getParameter("prix");
        
        
        
        
        
        Formation formation = new Formation(0,titre,formateur,duree_heures,prix);
        

        boolean success = formationDAO.ajouter(formation);
        if (success) {
            request.setAttribute("message", "Formation ajouté ");
            response.sendRedirect("ListerFormationServlet");
        } else {
            request.setAttribute("erreur", "Erreur ");
            request.getRequestDispatcher("ajouter.jsp").forward(request, response);
        }

	}

}
