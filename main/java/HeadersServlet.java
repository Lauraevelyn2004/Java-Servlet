import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

@WebServlet("/headers")
public class HeadersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h2>Servlet 1 - Análise de Cabeçalhos</h2>");
        out.println("<ul>");
        // Exibe cabeçalhos específicos solicitados na atividade [cite: 8, 9, 10, 11]
        out.println("<li><b>Navegador (User-Agent):</b> " + request.getHeader("User-Agent") + "</li>");
        out.println("<li><b>Página de origem (Referer):</b> " + request.getHeader("Referer") + "</li>");
        out.println("<li><b>Linguagem preferida (Accept-Language):</b> " + request.getHeader("Accept-Language") + "</li>");
        out.println("<li><b>Codificações aceitas (Accept-Encoding):</b> " + request.getHeader("Accept-Encoding") + "</li>");
        
        // Exibe IP e Versão HTTP [cite: 12, 13]
        out.println("<li><b>IP do usuário:</b> " + request.getRemoteAddr() + "</li>");
        out.println("<li><b>Versão HTTP utilizada:</b> " + request.getProtocol() + "</li>");
        out.println("</ul>");
        
        out.println("<h3>Todos os cabeçalhos enviados:</h3><ul>");
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            out.println("<li><b>" + headerName + ":</b> " + request.getHeader(headerName) + "</li>");
        }
        out.println("</ul>");
        out.println("</body></html>");
    }
}