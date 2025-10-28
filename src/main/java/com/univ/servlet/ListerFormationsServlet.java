package com.univ.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.dao.FormationDAO;
import com.univ.model.Formation;

/**
 * Servlet implementation class ListerFormationsServlet
 */
@WebServlet("/ListerFormationsServlet")
public class ListerFormationsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FormationDAO formationDAO ;
    
    public void init() {
 	   formationDAO = new FormationDAO();
    }
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ListerFormationsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        List<Formation> formations = formationDAO.lister();
        request.setAttribute("formations", formations);


        request.getRequestDispatcher("lister.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
