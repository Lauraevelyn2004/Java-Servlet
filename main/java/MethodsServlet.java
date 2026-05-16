import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/methods")
public class MethodsServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h2>Envie uma requisição OPTIONS para esta URL para ver os métodos suportados (ex: via Postman ou curl).</h2>");
    }
    
    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
     
        response.setHeader("Allow", "GET, POST, OPTIONS, HEAD");
        
        response.setStatus(HttpServletResponse.SC_OK);
    }
}