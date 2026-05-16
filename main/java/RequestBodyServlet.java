import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/request-body")
public class RequestBodyServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        // Recebe os dados do formulário 
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String mensagem = request.getParameter("mensagem");
        
        out.println("<html><body>");
        out.println("<h2>Servlet 2 - Corpo da Requisição (POST)</h2>");
        out.println("<p><b>Nome recebido:</b> " + (nome != null ? nome : "N/A") + "</p>");
        out.println("<p><b>E-mail recebido:</b> " + (email != null ? email : "N/A") + "</p>");
        out.println("<p><b>Mensagem recebida:</b> " + (mensagem != null ? mensagem : "N/A") + "</p>");
        out.println("</body></html>");
    }
}