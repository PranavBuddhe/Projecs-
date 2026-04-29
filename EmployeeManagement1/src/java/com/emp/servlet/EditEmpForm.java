
package com.emp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

import com.emp.bean.EmpBean;
import com.emp.dao.Empdao;

public class EditEmpForm extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try  {
                      String sid=request.getParameter("suid");
		int suid=Integer.parseInt(sid);
		EmpBean bean=Empdao.getRecordBySid(suid);
                out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Edit student Form</title>");
                 out.print("</head>");
                                    out.print("<h1>Edit student Form</h1>");
		out.print("<form action='Edit' method='post'>");
		out.print("<table>");
                
		out.print("<tr><td > Student Number :<input type='text' name='sid' value='"+bean.getNo()+"'/></td></tr>");
		out.print("<tr><td >Student Name :<input type='text' name='sname' value='"+bean.getName()+"'/></td></tr>");
                                
                              out.print("<tr><td > <input type='submit' value='Update Emp'/></td></tr>");

                                out.print("</table>");
                                
                                out.print("</form>");
                                
                                                  out.println("</body>");
                                out.println("</html>");
            out.close();
         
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
