import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/methods")
public class MethodsServlet extends HttpServlet {
    
    // Tratando requisição OPTIONS [cite: 25]
    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Exibe os métodos HTTP suportados [cite: 25, 44]
        response.setHeader("Allow", "GET, POST, OPTIONS, HEAD");
        response.setStatus(HttpServletResponse.SC_OK);
    }
    
    // Deixando um GET padrão apenas para avisar caso tente acessar pelo navegador
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<h2>Envie uma requisição OPTIONS para esta URL para ver os métodos suportados (ex: via Postman ou curl).</h2>");
    }
}