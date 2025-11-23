package mi.app;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(urlPatterns = {"/presupuesto"})
public class Presupuesto extends HttpServlet {
    
    static List<String> gastos = new ArrayList<>();
    static double total = 0;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<html>");
        out.println("<head><title>Mi Presupuesto</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; padding: 20px; background: #f0f0f0; }");
        out.println(".caja { background: white; padding: 30px; max-width: 500px; margin: 0 auto; border-radius: 8px; }");
        out.println("input { width: 100%; padding: 8px; margin: 5px 0; box-sizing: border-box; }");
        out.println("button { width: 100%; padding: 10px; background: green; color: white; border: none; cursor: pointer; }");
        out.println(".gasto { background: #eee; padding: 10px; margin: 5px 0; }");
        out.println(".total { background: green; color: white; padding: 10px; text-align: center; margin-top: 10px; }");
        out.println("</style></head>");
        out.println("<body>");
        out.println("<div class='caja'>");
        out.println("<h1>Mi Presupuesto</h1>");
        
        out.println("<form method='POST'>");
        out.println("<input type='text' name='desc' placeholder='Que gasté'>");
        out.println("<input type='number' name='monto' step='0.01' placeholder='Cuanto'>");
        out.println("<button type='submit'>Agregar</button>");
        out.println("</form>");
        
        out.println("<h2>Gastos:</h2>");
        for (int i = 0; i < gastos.size(); i++) {
            out.println("<div class='gasto'>");
            out.println(gastos.get(i));
            out.println("<a href='presupuesto?delete=" + i + "'>X</a>");
            out.println("</div>");
        }
        
        out.println("<div class='total'>Total: $" + String.format("%.2f", total) + "</div>");
        out.println("</div></body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        String desc = request.getParameter("desc");
        String monto = request.getParameter("monto");
        
        if (desc != null && monto != null && !desc.isEmpty()) {
            double m = Double.parseDouble(monto);
            gastos.add(desc + " - $" + m);
            total += m;
        }
        
        response.sendRedirect("presupuesto");
    }
}