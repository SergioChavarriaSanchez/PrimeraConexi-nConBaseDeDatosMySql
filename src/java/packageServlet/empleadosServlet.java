
package packageServlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.ResultSet;
import java.sql.SQLException;
import packageClass.EmpleadoDAO;


public class empleadosServlet extends HttpServlet {

    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String txtName = request.getParameter("txtName");
        String txtDepartament = request.getParameter("txtDepartament");
        
        
        // Insertamos el empleado usando DAO
        EmpleadoDAO dao = new EmpleadoDAO();
        dao.insertarEmpleado(txtName, txtDepartament);
        ResultSet resEmpleados = dao.listarEmpleados();

        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<style>");
            out.println("body{"
                    + "margin: 0 auto; "
                    + "text-align: center;"
                    + "background: radial-gradient(circle, white 50%, darkblue 100%);"
                    + "font-family: sans-serif;"
                    + "}"
                    + "table, th, td { border: 1px solid black; margin: 0 auto; margin-top: 100px; }");
            out.println("</style>");
            out.println("<head>");
            out.println("<title>Servlet empleadosServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<table>");
            out.println(" <tr>");
            out.println("  <th>Id</th>");
            out.println("  <th>Nombre</th>");
            out.println("  <th>Departamento</th>");
            out.println(" </tr>");

            try {
                while (resEmpleados.next()) {
                    out.println(" <tr>");
                    out.println("  <td>"+resEmpleados.getInt("id")+"</td>");
                    out.println("  <td>"+resEmpleados.getString("nombre")+"</td>");
                    out.println("  <td>"+resEmpleados.getString("departamento")+"</td>");
                    out.println(" </tr>");
                }
            } catch (SQLException ex) {
                throw new RuntimeException("SQL Exception", ex);
            }

            out.println("</table>");

            out.println("</body>");
            out.println("</html>");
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
