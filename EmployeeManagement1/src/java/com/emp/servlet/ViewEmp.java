
package com.emp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

import com.emp.bean.EmpBean;
import com.emp.dao.Empdao;


public class ViewEmp extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
   PrintWriter out = response.getWriter();
        try  {
           List<EmpBean> list=Empdao.view();
        
		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>View Student</title>");
		out.println("<table class='table table-bordered table-striped'>");
		out.println("<tr><th>sid</th><th> sName</th><th>");
		for(EmpBean bean:list)
                                    {
		out.print("<tr><td>"+bean.getNo()+"</td><td>"+bean.getName()+"</td><td><a href='EditEmpForm?sid="+bean.getNo()+"'>Edit</a></td><td>"+"</td><td><a href='DeleteEmp?sid="+bean.getNo()+"'>Delete</a></td><td>");
		
                                    }
		out.println("</table>");
                		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
        }
        
        catch(Exception e)
        {
            out.println(e);
        }
        finally
        {            
            out.close();
        }
        }
    

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
