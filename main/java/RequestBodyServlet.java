import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.stream.Collectors;

@WebServlet("/request-body")
public class RequestBodyServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String mensagem = request.getParameter("mensagem");
        

        String corpoBruto = request.getReader().lines().collect(Collectors.joining("&"));
        if (corpoBruto.isEmpty()) {
            corpoBruto = "nome=" + nome + " &email=" + email + " &mensagem=" + mensagem;
        }
        
        out.println("<html>");
        out.println("<head><title>Resultado - Servlet 2</title></head>");
        out.println("<body>");
        out.println("<h2>Servlet 2 - Manipulação de Corpo de Requisição (POST)</h2>");
        
        out.println("<h3>1. Dados Processados:</h3>");
        out.println("<p><b>Nome recebido:</b> " + (nome != null ? nome : "N/A") + "</p>");
        out.println("<p><b>E-mail recebido:</b> " + (email != null ? email : "N/A") + "</p>");
        out.println("<p><b>Mensagem recebida:</b> " + (mensagem != null ? mensagem : "N/A") + "</p>");
        
        out.println("<br><hr>");
        out.println("<h3>2. Conteúdo de Todo o Corpo da Requisição (Raw HTTP Body):</h3>");
        out.println("<pre style='background-color: #f4f4f4; padding: 10px; border: 1px solid #ddd;'>");
        out.println(corpoBruto);
        out.println("</pre>");
        
        out.println("</body></html>");
    }
}